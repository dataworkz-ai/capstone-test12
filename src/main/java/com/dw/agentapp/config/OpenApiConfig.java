package com.dw.agentapp.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.core.converter.AnnotatedType;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.core.converter.ResolvedSchema;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import jakarta.annotation.PostConstruct;
import com.dw.agentapp.web.rest.errors.ErrorResponse;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.method.HandlerMethod;

import java.util.List;
import java.util.Map;

@Configuration
public class OpenApiConfig {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${app.request-headers-config:[]}")
    private String requestHeadersConfig;

    private List<Map<String, Object>> headerDefs = List.of();

    @PostConstruct
    void parseHeaderConfig() {
        try {
            headerDefs = MAPPER.readValue(requestHeadersConfig, new TypeReference<>() {});
        } catch (Exception ignored) {
            // malformed config — skip header injection
        }
    }

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
            .info(new Info()
                .title(applicationName + " API")
                .description(applicationName + " REST API documentation")
                .version("0.0.1")
                .contact(new Contact()
                    .name("Dataworkz")
                    .url("https://dataworkz.com")
                    .email("support@dataworkz.com")));
    }

    /**
     * Adds every header defined in app.request-headers-config to all Swagger operations.
     * Each entry drives: header name, description, required flag, and optional regex pattern.
     */
    @Bean
    public OperationCustomizer globalRequestHeadersCustomizer() {
        return (Operation operation, HandlerMethod handlerMethod) -> {
            for (Map<String, Object> header : headerDefs) {
                String name = (String) header.get("name");
                if (name == null || name.isBlank()) continue;

                String description = (String) header.getOrDefault("description", "");
                boolean required = Boolean.TRUE.equals(header.get("required"));
                String pattern = (String) header.get("pattern");

                StringSchema schema = new StringSchema();
                if (pattern != null && !pattern.isBlank()) {
                    schema.pattern(pattern);
                }

                operation.addParametersItem(
                    new Parameter()
                        .in("header")
                        .name(name)
                        .description(description)
                        .required(required)
                        .schema(schema)
                );
            }
            return operation;
        };
    }

    /**
     * Documents the company API standard's Error Model (ErrorResponse) as the response schema for
     * every error status every generated operation can return: 400/500 always (any endpoint can hit
     * a validation failure or an unexpected exception), plus 404/409 for operations that take at
     * least one path variable (single-resource get/update/delete — not create or list-all).
     * Registers ErrorResponse/ErrorDetail in components.schemas once and references them by $ref.
     */
    @Bean
    public GlobalOpenApiCustomizer globalErrorResponseCustomizer() {
        return openApi -> {
            ResolvedSchema resolvedSchema = ModelConverters.getInstance().resolveAsResolvedSchema(
                new AnnotatedType(ErrorResponse.class)
            );
            resolvedSchema.referencedSchemas.forEach((name, schema) -> openApi.getComponents().addSchemas(name, schema));
            openApi.getComponents().addSchemas("ErrorResponse", resolvedSchema.schema);

            Content errorContent = new Content().addMediaType(
                "application/json",
                new MediaType().schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))
            );

            openApi.getPaths().values().forEach(pathItem ->
                pathItem.readOperations().forEach(operation -> {
                    ApiResponses responses = operation.getResponses();
                    if (responses == null) return;

                    boolean hasPathParam = operation.getParameters() != null &&
                        operation.getParameters().stream().anyMatch(p -> "path".equals(p.getIn()));

                    List<String> statuses = hasPathParam
                        ? List.of("400", "404", "409", "500")
                        : List.of("400", "500");
                    for (String status : statuses) {
                        if (responses.containsKey(status)) continue;
                        responses.addApiResponse(
                            status,
                            new ApiResponse().description(HttpStatus.valueOf(Integer.parseInt(status)).getReasonPhrase()).content(errorContent)
                        );
                    }
                })
            );
        };
    }
}
