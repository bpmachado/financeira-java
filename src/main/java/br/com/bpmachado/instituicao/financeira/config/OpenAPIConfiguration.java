package br.com.bpmachado.instituicao.financeira.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Instituição Financeira API",
                version = "v1",
                contact = @Contact(
                        name = "Bruno Machado",
                        email = "bpmachado@gmail.com",
                        url = "https://github.com/bpmachado"
                )
        )
)


public class OpenAPIConfiguration {

    @Bean
    public OpenApiCustomizer ignorePageableAndSort() {
        return openApi -> {
        };
    }
}
