package com.alfarays;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@ComponentScans({@ComponentScan("com.alfarays.resources")})
//@EnableJpaRepositories("com.alfarays.repository")
//@EntityScan("com.alfarays.entity")
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
        info = @Info(
                title = "Accounts microservices REST API documentation.",
                description = "EasyBank Accounts microservices REST API documentation.",
                version = "v1.0",
                contact = @Contact(
                        name = "Rupesh Sharma",
                        email = "sharma.rupesh2053@gmail.com",
                        url = "alfarays-software-solutions.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "alfarays-software-solutions.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "",
                url = ""
        )
)
public class AccountApplication {
    public static void main(String[] args) {
        SpringApplication.run(AccountApplication.class, args);
    }
}
