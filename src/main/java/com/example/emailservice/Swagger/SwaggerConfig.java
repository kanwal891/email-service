package com.example.emailservice.Swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuration class for customizing Swagger/OpenAPI documentation for the Email Service API.
 * 
 * <p>This class configures the OpenAPI specification that powers the interactive API documentation
 * available through Swagger UI. It provides metadata about the API and configures server information.</p>
 *
 * <p><b>Key Features:</b></p>
 * <ul>
 *   <li>Configurable server URL through properties</li>
 *   <li>Comprehensive API metadata including version, description, and contact information</li>
 *   <li>License information for API consumers</li>
 *   <li>Automatic integration with springdoc-openapi</li>
 * </ul>
 *
 * <p><b>Configuration Properties:</b></p>
 * <ul>
 *   <li><code>swagger.server.url</code> - Base URL for the API server (default: http://localhost:8080)</li>
 *   <li><code>swagger.contact.name</code> - Contact name for API support</li>
 *   <li><code>swagger.contact.email</code> - Contact email for API support</li>
 * </ul>
 *
 * <p><b>Accessing Documentation:</b></p>
 * <ul>
 *   <li>OpenAPI JSON: <code>/v3/api-docs</code></li>
 *   <li>Swagger UI: <code>/swagger-ui.html</code></li>
 *   <li>Custom API docs endpoint: <code>/api-docs</code></li>
 * </ul>
 * 
 * @see <a href="https://springdoc.org">springdoc-openapi</a>
 * @see OpenAPI
 * @since 1.0
 * @version 1.1
 */
@Configuration
public class SwaggerConfig {

    /**
     * The base URL for the API server, configurable via properties.
     * Defaults to "http://localhost:8080" if not specified.
     */
    @Value("${swagger.server.url:http://localhost:8080}")
    private String serverUrl;

    /**
     * Contact name for API support, configurable via properties.
     */
    @Value("${swagger.contact.name:GenBoot Support}")
    private String contactName;

    /**
     * Contact email for API support, configurable via properties.
     */
    @Value("${swagger.contact.email:support@genboot.com}")
    private String contactEmail;

    /**
     * Creates and configures the OpenAPI specification bean.
     *
     * <p>This configuration:</p>
     * <ul>
     *   <li>Sets the server URL from configuration</li>
     *   <li>Provides comprehensive API metadata including:
     *     <ul>
     *       <li>Title and version</li>
     *       <li>Detailed description</li>
     *       <li>Contact information</li>
     *       <li>License information</li>
     *     </ul>
     *   </li>
     *   <li>Follows OpenAPI 3.0 specification standards</li>
     * </ul>
     *
     * @return Fully configured {@link OpenAPI} instance ready for documentation generation
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                    new Server()
                        .url(serverUrl)
                        .description("Production Server URL")
                ))
                .info(new Info()
                        .title("GenBoot Email Service API")
                        .version("1.0")
                        .description("""
                            Comprehensive API documentation for GenBoot's Email Service. \
                            This service provides endpoints for sending emails with and without attachments, \
                            with support for OAuth2 authentication and advanced email features.
                            """)
                        .contact(new Contact()
                                .name(contactName)
                                .email(contactEmail)
                                .url("https://genboot.com/support"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}