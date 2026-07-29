package vn.daijava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AppConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Tắt CSRF (Bảo vệ chống giả mạo request). Bắt buộc tắt khi làm REST API nếu không Postman sẽ bị lỗi 403.
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Cấu hình phân quyền đường dẫn
                .authorizeHttpRequests(auth -> auth
                        // Mở khóa toàn bộ API của category, product và màn hình Swagger
                        .requestMatchers("/api/v1/categories/**", "/api/v1/products/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()

                        // Các đường dẫn khác thì vẫn bắt buộc đăng nhập (hoặc bạn có thể dùng .permitAll() cho tất cả nếu muốn)
                        .anyRequest().authenticated()
                )

                // 3. TẮT form đăng nhập mặc định (cái giao diện web bạn vừa chụp ảnh)
                .formLogin(AbstractHttpConfigurer::disable)

                // 4. Tắt popup đăng nhập cơ bản của trình duyệt
                .httpBasic(AbstractHttpConfigurer::disable);

        return http.build();
    }
}