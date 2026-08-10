package vn.daijava.config;

import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class FlywayConfig {

    @Bean
    public Flyway flyway(DataSource dataSource) {
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .locations("classpath:db/migration") // Báo cho nó biết tìm file ở đâu
                .baselineOnMigrate(true) // Bỏ qua nếu DB đã có sẵn
                .load();

        System.out.println("====== FLYWAY ĐANG ĐƯỢC ÉP CHẠY BẰNG TAY ======");
        flyway.migrate(); // Ép nó chạy các file SQL
        return flyway;
    }
}