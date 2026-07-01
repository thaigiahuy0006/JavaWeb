package com.VietChill.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Lấy đường dẫn tuyệt đối của thư mục chứa ảnh trên ổ cứng máy tính của bác
        String imagePath = Paths.get("src/main/resources/static/images").toUri().toString();

        // Ép Spring Boot: Cứ thấy link nào bắt đầu bằng /images/ thì phải chui thẳng vào ổ cứng để lấy file mới nhất!
        registry.addResourceHandler("/images/**")
                .addResourceLocations(imagePath);
        registry.addResourceHandler("/images/**").addResourceLocations("classpath:/static/images/");
    }
}