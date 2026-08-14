package com.dw.agentapp.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Validates required request headers and their regex patterns on every inbound request.
 * Header definitions are read from app.request-headers-config (JSON array in application.properties).
 *
 * Each entry supports:
 *   name        – HTTP header name (case-insensitive per HTTP spec)
 *   required    – if true, a missing or blank value returns HTTP 400
 *   pattern     – optional Java regex; a present value that does not match returns HTTP 400
 *   description – informational only (surfaced in Swagger via OpenApiConfig)
 */
@Component
public class RequestHeaderFilter extends OncePerRequestFilter {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Value("${app.request-headers-config:[]}")
    private String requestHeadersConfig;

    private List<Map<String, Object>> headerDefs = List.of();
    private final Map<String, Pattern> compiledPatterns = new HashMap<>();

    @PostConstruct
    void parseHeaderConfig() {
        try {
            headerDefs = MAPPER.readValue(requestHeadersConfig, new TypeReference<>() {});
            for (Map<String, Object> def : headerDefs) {
                String name = (String) def.get("name");
                String pattern = (String) def.get("pattern");
                if (name != null && !name.isBlank() && pattern != null && !pattern.isBlank()) {
                    compiledPatterns.put(name, Pattern.compile(pattern));
                }
            }
        } catch (Exception e) {
            logger.warn("RequestHeaderFilter: failed to parse app.request-headers-config — skipping header validation", e);
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        // Only validate the actual REST API surface. Swagger UI assets, the OpenAPI
        // spec itself, actuator/management endpoints, and other infrastructure paths
        // must stay reachable without these headers.
        return !request.getServletPath().startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        for (Map<String, Object> def : headerDefs) {
            String name = (String) def.get("name");
            if (name == null || name.isBlank()) continue;

            boolean required = Boolean.TRUE.equals(def.get("required"));
            String value = request.getHeader(name);

            if (required && (value == null || value.isBlank())) {
                sendError(request, response, "Required header '" + name + "' is missing or empty.");
                return;
            }

            Pattern pattern = compiledPatterns.get(name);
            if (value != null && !value.isBlank() && pattern != null && !pattern.matcher(value).matches()) {
                sendError(request, response,
                    "Header '" + name + "' value does not match the required pattern: " + pattern.pattern());
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

    // Emits the SAME body shape as the app-wide ErrorResponse ({transactionId, code, message}) so this
    // pre-controller header-validation 400 is indistinguishable from an ExceptionTranslator-produced one.
    // transactionId echoes the caller's x-correlation-id (omitted when absent); code/header name come
    // from config.Constants (same package). Built by hand rather than via ErrorResponse because a servlet
    // filter runs before Spring populates RequestContextHolder, which ErrorResponse relies on.
    private void sendError(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        response.setContentType("application/json;charset=UTF-8");
        String correlationId = request.getHeader(Constants.CORRELATION_ID_HEADER);
        StringBuilder body = new StringBuilder("{");
        if (correlationId != null && !correlationId.isBlank()) {
            body.append("\"transactionId\":\"").append(jsonEscape(correlationId)).append("\",");
        }
        body.append("\"code\":\"").append(Constants.ERROR_VALIDATION_CODE).append("\",");
        body.append("\"message\":\"").append(jsonEscape(message)).append("\"}");
        response.getWriter().write(body.toString());
    }

    private static String jsonEscape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
