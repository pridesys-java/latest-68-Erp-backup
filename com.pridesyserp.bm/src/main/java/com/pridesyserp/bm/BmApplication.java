package com.pridesyserp.bm;

import com.pridesyserp.core.config.AppConfig;
import com.pridesyserp.core.intercepter.AuthInterceptor;
import java.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
/**
 *
 * @author Asif Ahmed on 18-Dec-2022
 */

@EnableAutoConfiguration
@EntityScan("com.pridesyserp.*")
@EnableJpaRepositories("com.pridesyserp.*")
@EnableSwagger2
@SpringBootApplication
@ComponentScan(basePackages = {"com.pridesyserp.*"})
public class BmApplication extends SpringBootServletInitializer implements WebMvcConfigurer {

    public static void main(String[] args) {
        AppConfig.loadConfig();
        System.setProperty("server.servlet.context-path", AppConfig.getCONTEXT_PATH());
        System.setProperty("server.port", AppConfig.getSERVER_PORT());
        SpringApplication.run(BmApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(BmApplication.class);
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public void handle(HttpMessageNotReadableException e) {
        logger.warn("Returning HTTP 400 Bad Request", e);
    }

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns(Arrays.asList(AppConfig.FILTERRING_PATH_PATTERNS))
                .excludePathPatterns(Arrays.asList(AppConfig.NONFILTERRING_PATH_PATTERNS));
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedMethods("POST", "OPTIONS");
    }
}
