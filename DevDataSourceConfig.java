package com.ubs.dq;

import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;

@SpringBootApplication
public class TestingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestingApplication.class, args);
    }

    /**
     * DEV DataSource Configuration
     * Runs only when profile = dev or default
     */
    @Configuration
    @Profile({"dev", "default"})
    static class DevDataSourceConfig {

        private static final Logger log =
                LoggerFactory.getLogger(DevDataSourceConfig.class);

        private final Environment env;

        public DevDataSourceConfig(Environment env) {
            this.env = env;
        }

        @Bean(name = "dataSource")
        public DataSource devTestdataSource() {

            log.info("Method: devTestdataSource");

            // Read environment variable (app_env)
            String environment =
                    System.getenv("app_env") != null
                            ? System.getenv("app_env")
                            : "dev";

            log.info("System.getenv(app_env) = {}", environment);

            String url = env.getProperty(environment + ".url");
            String user = env.getProperty(environment + ".username");
            String password = env.getProperty(environment + ".password");

            log.info("URL = {}, USER = {}", url, user);

            HikariDataSource dataSource = new HikariDataSource();

            dataSource.setDriverClassName("org.postgresql.Driver");
            dataSource.setJdbcUrl(url);
            dataSource.setUsername(user);
            dataSource.setPassword(password);

            log.info("DATASOURCE CREATED");

            return dataSource;
        }
    }
}
