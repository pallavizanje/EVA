
import com.zaxxer.hikari.HikariDataSource;
import jakarta.sql.DataSource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {

        // Activate DEV profile
        System.setProperty("spring.profiles.active", "dev");

        SpringApplication.run(DemoApplication.class, args);
    }

    // 🔥 DEV DATASOURCE CONFIG INSIDE MAIN CLASS
    @Configuration
    @Profile("dev")
    @PropertySource(value = "file:./DQF.dev.properties", ignoreResourceNotFound = false)
    static class DevDataSourceConfig {

        private final Environment env;

        public DevDataSourceConfig(Environment env) {
            this.env = env;
        }

        @Bean(name = "dataSource")
        public DataSource devDataSource() {

            HikariDataSource ds = new HikariDataSource();

            ds.setDriverClassName(env.getProperty("spring.datasource.driver-class-name"));
            ds.setJdbcUrl(env.getProperty("spring.datasource.url"));
            ds.setUsername(env.getProperty("spring.datasource.username"));
            ds.setPassword(env.getProperty("spring.datasource.password"));

            System.out.println("✅ DEV DataSource loaded from DQF.dev.properties");

            return ds;
        }
    }
}
