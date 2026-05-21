package com.pridesyserp.fs;

import com.pridesyserp.core.intercepter.AuthInterceptor;
import com.pridesyserp.core.config.AppConfig;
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
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@EnableAsync
@EnableAutoConfiguration
@EntityScan("com.pridesyserp.*")
@EnableJpaRepositories("com.pridesyserp.*")
@EnableSwagger2
@SpringBootApplication
@ComponentScan( basePackages = {"com.pridesyserp.*"})
public class FsApplication extends  SpringBootServletInitializer implements WebMvcConfigurer {
    
	public static void main(String[] args) {
            AppConfig.loadConfig();
            System.setProperty("server.servlet.context-path", AppConfig.getCONTEXT_PATH());
            System.setProperty("server.port", AppConfig.getSERVER_PORT());
	    SpringApplication.run(FsApplication.class, args);
	}
        
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(FsApplication.class);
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











