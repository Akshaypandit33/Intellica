package com.lms.identityservice.Config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Configuration
public class SchemaInitializer {

    @Bean
    public ApplicationRunner schemaCreator(DataSource dataSource) {
        return args -> {
            try (Connection conn = dataSource.getConnection();
                 Statement stmt = conn.createStatement()) {

                stmt.execute("CREATE SCHEMA IF NOT EXISTS global_metadata");
                stmt.execute("CREATE SCHEMA IF NOT EXISTS tenant_metadata");

                System.out.println("Schemas created successfully before Hibernate!");
            }
        };
    }
}
