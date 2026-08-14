package com.dw.agentapp.errors;

import static com.dw.agentapp.config.Constants.ERROR_VALIDATION_CODE;
import static org.springframework.core.annotation.AnnotatedElementUtils.findMergedAnnotation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.net.URI;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.lang.Nullable;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import tech.jhipster.config.JHipsterConstants;
import tech.jhipster.web.rest.errors.ProblemDetailWithCause;
import tech.jhipster.web.rest.errors.ProblemDetailWithCause.ProblemDetailWithCauseBuilder;
import tech.jhipster.web.util.HeaderUtil;

/**
 * Controller advice to translate server-side exceptions into the company API standard's Error
 * Model ({@link ErrorResponse}: transactionId/code/message/details).
 *
 * Internally still resolves status/title/detail/field-errors via JHipster's ProblemDetailWithCause
 * machinery (battle-tested exception-type handling, incl. jakarta.validation.ConstraintViolationException
 * from @Validated method-parameter constraints, e.g. @Pattern/@Size on @PathVariable) — only the final
 * response body shape is replaced, at {@link #toErrorResponse(ProblemDetailWithCause)}.
 */
@ControllerAdvice
public class ExceptionTranslator extends ResponseEntityExceptionHandler {

    private static final String FIELD_ERRORS_KEY = "fieldErrors";
    private static final String MESSAGE_KEY = "message";
    private static final String PATH_KEY = "path";
    private static final boolean CASUAL_CHAIN_ENABLED = false;

    private static final Logger LOG = LoggerFactory.getLogger(ExceptionTranslator.class);

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final Environment env;
    private final MessageSource messageSource;

    public ExceptionTranslator(Environment env, MessageSource messageSource) {
        this.env = env;
        this.messageSource = messageSource;
    }

    /**
     * Business-rule failures thrown by service code. Rendered here rather than in the service so every
     * error response — framework validation, Bean Validation, or business logic — has the identical
     * ErrorResponse shape, including per-field {@code details}.
     */
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Object> handleApiException(ApiException ex, NativeWebRequest request) {
        ErrorResponse body = ErrorResponse
            .builder()
            .code(ex.getCode())
            .message(ex.getMessage())
            .details(ex.getDetails())
            .build();
        LOG.warn("API business exception: status={}, code={}, message={}", ex.getStatus(), ex.getCode(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(body);
    }

    @ExceptionHandler
    public ResponseEntity<Object> handleAnyException(Throwable ex, NativeWebRequest request) {
        ProblemDetailWithCause pdCause = wrapAndCustomizeProblem(ex, request);
        HttpStatusCode statusCode = HttpStatusCode.valueOf(pdCause.getStatus());
        logHandledException(ex, pdCause, request);
        return handleExceptionInternal((Exception) ex, pdCause, buildHeaders(ex), statusCode, request);
    }

    @Nullable
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
        Exception ex,
        @Nullable Object body,
        HttpHeaders headers,
        HttpStatusCode statusCode,
        WebRequest request
    ) {
        ProblemDetailWithCause pdCause = body instanceof ProblemDetailWithCause existing
            ? existing
            : wrapAndCustomizeProblem((Throwable) ex, (NativeWebRequest) request);
        return super.handleExceptionInternal(ex, toErrorResponse(pdCause), headers, statusCode, request);
    }

    /**
     * Converts the internally-resolved ProblemDetailWithCause into the company API standard's
     * ErrorResponse shape: transactionId is resolved by ErrorResponse itself from the caller's
     * {@code x-correlation-id} header (so it matches the SuccessResponse for the same request and is
     * omitted when absent — never a random UUID), code is the HTTP status's enum name (e.g.
     * "BAD_REQUEST"), message is the same resolved message JHipster would have put in the "message"
     * property, and details carries one entry per field validation failure (empty for non-validation
     * errors).
     */
    private ErrorResponse toErrorResponse(ProblemDetailWithCause problem) {
        Map<String, Object> properties = problem.getProperties();
        Object rawMessage = properties != null ? properties.get(MESSAGE_KEY) : null;
        String message = rawMessage instanceof String text && StringUtils.isNotBlank(text) ? text : problem.getDetail();

        List<ErrorDetail> details = null;
        Object fieldErrors = properties != null ? properties.get(FIELD_ERRORS_KEY) : null;
        if (fieldErrors instanceof List<?> fieldErrorList) {
            details = fieldErrorList
                .stream()
                .filter(FieldErrorVM.class::isInstance)
                .map(FieldErrorVM.class::cast)
                .map(f -> ErrorDetail.builder().code(ERROR_VALIDATION_CODE).target(f.getField()).description(f.getMessage()).build())
                .toList();
        }

        return ErrorResponse
            .builder()
            .code(HttpStatus.valueOf(problem.getStatus()).name())
            .message(message)
            .details(details)
            .build();
    }

    protected ProblemDetailWithCause wrapAndCustomizeProblem(Throwable ex, NativeWebRequest request) {
        return customizeProblem(getProblemDetailWithCause(ex), ex, request);
    }

    private ProblemDetailWithCause getProblemDetailWithCause(Throwable ex) {
        if (
            ex instanceof ErrorResponseException exp && exp.getBody() instanceof ProblemDetailWithCause problemDetailWithCause
        ) return problemDetailWithCause;
        return ProblemDetailWithCauseBuilder.instance().withStatus(toStatus(ex).value()).build();
    }

    protected ProblemDetailWithCause customizeProblem(ProblemDetailWithCause problem, Throwable err, NativeWebRequest request) {
        if (problem.getStatus() <= 0) problem.setStatus(toStatus(err));

        if (problem.getType() == null || problem.getType().equals(URI.create("about:blank"))) problem.setType(getMappedType(err));

        // higher precedence to Custom/ResponseStatus types
        String title = extractTitle(err, problem.getStatus());
        String problemTitle = problem.getTitle();
        if (problemTitle == null || !problemTitle.equals(title)) {
            problem.setTitle(title);
        }

        if (problem.getDetail() == null) {
            // higher precedence to cause
            problem.setDetail(getCustomizedErrorDetails(err));
        }

        Map<String, Object> problemProperties = problem.getProperties();
        problem.setProperty(MESSAGE_KEY, resolveLocalizedMessage(err, problem));

        if (problemProperties == null || !problemProperties.containsKey(PATH_KEY)) problem.setProperty(PATH_KEY, getPathValue(request));

        if (
            (err instanceof MethodArgumentNotValidException fieldException) &&
            (problemProperties == null || !problemProperties.containsKey(FIELD_ERRORS_KEY))
        ) problem.setProperty(FIELD_ERRORS_KEY, getFieldErrors(fieldException));

        if (
            (err instanceof ConstraintViolationException constraintException) &&
            (problemProperties == null || !problemProperties.containsKey(FIELD_ERRORS_KEY))
        ) problem.setProperty(FIELD_ERRORS_KEY, getFieldErrors(constraintException));

        problem.setCause(buildCause(err.getCause(), request).orElse(null));

        return problem;
    }

    private String extractTitle(Throwable err, int statusCode) {
        return getCustomizedTitle(err) != null ? getCustomizedTitle(err) : extractTitleForResponseStatus(err, statusCode);
    }

    private List<FieldErrorVM> getFieldErrors(MethodArgumentNotValidException ex) {
        return ex
            .getBindingResult()
            .getFieldErrors()
            .stream()
            .map(f ->
                new FieldErrorVM(
                    f.getObjectName().replaceFirst("DTO$", ""),
                    f.getField(),
                    StringUtils.isNotBlank(f.getDefaultMessage()) ? f.getDefaultMessage() : f.getCode()
                )
            )
            .toList();
    }

    private List<FieldErrorVM> getFieldErrors(ConstraintViolationException ex) {
        return ex
            .getConstraintViolations()
            .stream()
            .map(v -> {
                String propertyPath = v.getPropertyPath().toString();
                String fieldName = propertyPath.contains(".")
                    ? propertyPath.substring(propertyPath.lastIndexOf('.') + 1)
                    : propertyPath;
                return new FieldErrorVM("path", fieldName, v.getMessage());
            })
            .toList();
    }

    private String extractTitleForResponseStatus(Throwable err, int statusCode) {
        ResponseStatus specialStatus = extractResponseStatus(err);
        return specialStatus == null ? HttpStatus.valueOf(statusCode).getReasonPhrase() : specialStatus.reason();
    }

    private String extractURI(NativeWebRequest request) {
        HttpServletRequest nativeRequest = request.getNativeRequest(HttpServletRequest.class);
        return nativeRequest != null ? nativeRequest.getRequestURI() : StringUtils.EMPTY;
    }

    private HttpStatus toStatus(final Throwable throwable) {
        // Let the ErrorResponse take this responsibility
        if (throwable instanceof org.springframework.web.ErrorResponse err) return HttpStatus.valueOf(err.getBody().getStatus());

        return Optional.ofNullable(getMappedStatus(throwable)).orElse(
            Optional.ofNullable(resolveResponseStatus(throwable)).map(ResponseStatus::value).orElse(HttpStatus.INTERNAL_SERVER_ERROR)
        );
    }

    private ResponseStatus extractResponseStatus(final Throwable throwable) {
        return Optional.ofNullable(resolveResponseStatus(throwable)).orElse(null);
    }

    private ResponseStatus resolveResponseStatus(final Throwable type) {
        final ResponseStatus candidate = findMergedAnnotation(type.getClass(), ResponseStatus.class);
        return candidate == null && type.getCause() != null ? resolveResponseStatus(type.getCause()) : candidate;
    }

    private URI getMappedType(Throwable err) {
        if (err instanceof MethodArgumentNotValidException) return ErrorConstants.CONSTRAINT_VIOLATION_TYPE;
        if (err instanceof ConstraintViolationException) return ErrorConstants.CONSTRAINT_VIOLATION_TYPE;
        return ErrorConstants.DEFAULT_TYPE;
    }

    private String getMappedMessageKey(Throwable err) {
        if (err instanceof MethodArgumentNotValidException) {
            return ErrorConstants.ERR_VALIDATION;
        } else if (err instanceof ConstraintViolationException) {
            return ErrorConstants.ERR_VALIDATION;
        } else if (err instanceof ConcurrencyFailureException || err.getCause() instanceof ConcurrencyFailureException) {
            return ErrorConstants.ERR_CONCURRENCY_FAILURE;
        }
        return null;
    }



    private void logHandledException(Throwable ex, ProblemDetailWithCause problem, NativeWebRequest request) {
        String path = getPathValue(request).toString();
        Map<String, Object> problemProperties = problem.getProperties();
        Object responseMessage = problemProperties != null ? problemProperties.get(MESSAGE_KEY) : null;
        String message = responseMessage != null ? String.valueOf(responseMessage) : extractFallbackMessage(ex, problem);
        String detail = StringUtils.defaultIfBlank(problem.getDetail(), message);

        if (problem.getStatus() >= 500) {
            LOG.error(
                "API exception: status={}, path={}, type={}, message={}, detail={}",
                problem.getStatus(),
                path,
                ex.getClass().getSimpleName(),
                message,
                detail,
                ex
            );
        } else {
            LOG.warn(
                "API exception: status={}, path={}, type={}, message={}, detail={}",
                problem.getStatus(),
                path,
                ex.getClass().getSimpleName(),
                message,
                detail
            );
        }
    }

    private String resolveLocalizedMessage(Throwable err, ProblemDetailWithCause problem) {
        String fallbackMessage = extractFallbackMessage(err, problem);
        if (err instanceof BadRequestAlertException badRequestAlertException) {
            return messageSource.getMessage(
                "error." + badRequestAlertException.getErrorKey(),
                new Object[] { badRequestAlertException.getEntityName() },
                fallbackMessage,
                org.springframework.context.i18n.LocaleContextHolder.getLocale()
            );
        }

        String messageKey = getMappedMessageKey(err);
        if (messageKey != null) {
            return messageSource.getMessage(messageKey, null, fallbackMessage, org.springframework.context.i18n.LocaleContextHolder.getLocale());
        }

        String defaultReason = HttpStatus.valueOf(problem.getStatus()).getReasonPhrase();
        if (StringUtils.isNotBlank(problem.getTitle()) && !problem.getTitle().equals(defaultReason)) {
            return problem.getTitle();
        }

        return messageSource.getMessage(
            "error.http." + problem.getStatus(),
            null,
            fallbackMessage,
            org.springframework.context.i18n.LocaleContextHolder.getLocale()
        );
    }

    private String extractFallbackMessage(Throwable err, ProblemDetailWithCause problem) {
        Map<String, Object> problemProperties = problem.getProperties();
        if (problemProperties != null) {
            Object existingMessage = problemProperties.get(MESSAGE_KEY);
            if (existingMessage instanceof String existingText && StringUtils.isNotBlank(existingText)) {
                return existingText;
            }
        }
        if (StringUtils.isNotBlank(problem.getTitle())) {
            return problem.getTitle();
        }
        if (StringUtils.isNotBlank(problem.getDetail())) {
            return problem.getDetail();
        }
        return extractTitle(err, problem.getStatus());
    }

    private String getCustomizedTitle(Throwable err) {
        if (err instanceof MethodArgumentNotValidException) return "Method argument not valid";
        if (err instanceof ConstraintViolationException) return "Constraint violation";
        return null;
    }

    private String getCustomizedErrorDetails(Throwable err) {
        Collection<String> activeProfiles = Arrays.asList(env.getActiveProfiles());
        if (activeProfiles.contains(JHipsterConstants.SPRING_PROFILE_PRODUCTION)) {
            if (err instanceof HttpMessageConversionException) return "Unable to convert http message";
            if (err instanceof DataAccessException) return "Failure during data access";
            if (containsPackageName(err.getMessage())) return "Unexpected runtime exception";
        }
        return err.getCause() != null ? err.getCause().getMessage() : err.getMessage();
    }

    private HttpStatus getMappedStatus(Throwable err) {
        // Where we disagree with Spring defaults
        if (err instanceof ConcurrencyFailureException) return HttpStatus.CONFLICT;
        if (err instanceof ConstraintViolationException) return HttpStatus.BAD_REQUEST;
        // A malformed/unparseable request body (bad JSON syntax, wrong type coercion, a date/time
        // string that doesn't match its @JsonFormat pattern, etc.) is bad client input, not a server
        // fault — HttpMessageConversionException has no @ResponseStatus of its own, so without this
        // it would otherwise fall through to the 500 default below.
        if (err instanceof HttpMessageConversionException) return HttpStatus.BAD_REQUEST;
        return null;
    }

    private URI getPathValue(NativeWebRequest request) {
        if (request == null) return URI.create("about:blank");
        return URI.create(extractURI(request));
    }

    private HttpHeaders buildHeaders(Throwable err) {
        return err instanceof BadRequestAlertException badRequestAlertException
            ? HeaderUtil.createFailureAlert(
                applicationName,
                true,
                badRequestAlertException.getEntityName(),
                badRequestAlertException.getErrorKey(),
                badRequestAlertException.getMessage()
            )
            : null;
    }

    public Optional<ProblemDetailWithCause> buildCause(final Throwable throwable, NativeWebRequest request) {
        if (throwable != null && isCasualChainEnabled()) {
            return Optional.of(customizeProblem(getProblemDetailWithCause(throwable), throwable, request));
        }
        return Optional.ofNullable(null);
    }

    private boolean isCasualChainEnabled() {
        // Customize as per the needs
        return CASUAL_CHAIN_ENABLED;
    }

    private boolean containsPackageName(String message) {
        // This list is for sure not complete
        return StringUtils.containsAny(message, "org.", "java.", "net.", "jakarta.", "javax.", "com.", "io.", "de.", "com.dw.agentapp");
    }
}
