package kr.java.thymeleaf.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // org.springframework.beans.factory.annotation.Value;
    @Value("${file.upload-dir}")
    private String uploadDir;

    @Value("${file.storage.type}")
    private String storageType;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        if ("local".equals(storageType)) {
            Path path = Paths.get(uploadDir);

            String absolutePath = path.isAbsolute()
                    ? path.normalize().toString()
                    : path.toAbsolutePath().normalize().toString();

            registry.addResourceHandler("/files/**")
                    .addResourceLocations("file:" + absolutePath + "/")
                    .setCachePeriod(3600);
        }
    }
}
