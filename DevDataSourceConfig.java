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

        // Optional: force dev profile if not passed
        System.setProperty("spring.profiles.active", "dev");

        SpringApplication.run(TestingApplication.class, args);
    }

    /**
     * DEV DataSource Configuration
     * Loads properties from ROOT: DQF.dev.properties
     */
    @Configuration
    @Profile({"dev", "default"})
    @PropertySource(value = "file:./DQF.dev.properties", ignoreResourceNotFound = false)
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

            // 🔥 Read environment variable app_env
            String environment =
                    System.getenv("app_env") != null
                            ? System.getenv("app_env")
                            : "spring.datasource";

            log.info("System.getenv(app_env) = {}", environment);

            // 🔥 Since your properties use spring.datasource.*
            String url = env.getProperty(environment + ".url");
            String user = env.getProperty(environment + ".username");
            String password = env.getProperty(environment + ".password");
            String driver = env.getProperty(environment + ".driver-class-name");

            log.info("URL = {}, USER = {}", url, user);

            HikariDataSource dataSource = new HikariDataSource();

            dataSource.setDriverClassName(driver);
            dataSource.setJdbcUrl(url);
            dataSource.setUsername(user);
            dataSource.setPassword(password);

            log.info("✅ DEV DATASOURCE CREATED");

            return dataSource;
        }
    }
}
