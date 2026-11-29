package ies.belgrano.turnos.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración global de OpenAPI / Swagger para la API de Turnos.
 * Define los metadatos generales y el esquema de autenticación JWT Bearer.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Gestión de Turnos Hospitalarios - Salud Mendoza",
                version = "v1",
                description = "API REST para la gestión integral de turnos médicos, agendas, pacientes, historial clínico y administración hospitalaria con autenticación JWT.",
                contact = @Contact(name = "Equipo Salud Mza - IES Manuel Belgrano")
        )
)
@SecurityScheme(
        name = "bearerAuth",
        description = "Token JWT de autenticación. Ingresar el token obtenido en /api/v1/auth/login (sin el prefijo 'Bearer ').",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}

