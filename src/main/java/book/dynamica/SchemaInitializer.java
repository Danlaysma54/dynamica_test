package book.dynamica;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Slf4j
public class SchemaInitializer implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String schemaName = environment.getProperty("spring.liquibase.default-schema");
        String url = environment.getProperty("spring.datasource.url");
        String user = environment.getProperty("spring.datasource.username");
        String pass = environment.getProperty("spring.datasource.password");

        if (schemaName != null && url != null) {
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 Statement st = conn.createStatement()) {
                st.execute("CREATE SCHEMA IF NOT EXISTS " + schemaName);
                log.info("Schema {} created successfully.", schemaName);
            } catch (Exception e) {
                log.error("couldn't roll in schema: exMessage=[{}]", e.getMessage(), e);
                throw new RuntimeException("Could not create schema before startup", e);
            }
        }
    }
}