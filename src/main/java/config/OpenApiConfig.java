package config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080/api/v1");
        localServer.setDescription("Servidor local de desarrollo");

        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion de Estudiantes")
                        .version("1.0.0")
                        .description("API REST para la gestion de estudiantes con operaciones CRUD y paginacion. " +
                                      "Incluye validacion de datos con Jakarta Validation y documentacion Swagger/OpenAPI.")
                        .contact(new Contact()
                                .name("Soporte Tecnico")
                                .email("soporte@upn.pe")
                                .url("https://www.upn.pe"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(localServer));
    }
}