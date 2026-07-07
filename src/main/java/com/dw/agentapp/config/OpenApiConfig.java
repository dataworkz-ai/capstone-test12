package com.dw.agentapp.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import jakarta.annotation.PostConstruct;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
}
