package us.dtaylor.docsapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.port:8000}")
    private String serverPort;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Docs API - OPA Authorization Demo")
                        .version("1.0.0")
                        .description("""
                                REST API for document management with Open Policy Agent (OPA) authorization.
                                
                                ## Authentication
                                All document endpoints require an `X-User` header with a valid user ID.
                                
                                ## Available Users
                                - `u-alice` - Regular user in Planning department
                                - `u-bob` - Manager in Architecture department  
                                - `u-admin` - Admin in Security department
                                
                                ## Authorization
                                Document operations (read, update, delete) are authorized through OPA policies.
                                The authorization decision and reason are included in the response.
                                
                                ## Example Usage
                                ```bash
                                # Get all documents
                                curl -H "X-User: u-alice" http://localhost:8000/api/docs
                                
                                # Read a specific document
                                curl -H "X-User: u-bob" http://localhost:8000/api/docs/doc-2
                                
                                # Create a document
                                curl -X POST -H "X-User: u-alice" -H "Content-Type: application/json" \\
                                  -d '{"id":"doc-4","title":"New Doc","ownerId":"u-alice","department":"Planning"}' \\
                                  http://localhost:8000/api/docs
                                ```
                                """)
                        .contact(new Contact()
                                .name("API Support")
                                .email("support@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:" + serverPort)
                                .description("Local Development Server")
                ));
    }
}

