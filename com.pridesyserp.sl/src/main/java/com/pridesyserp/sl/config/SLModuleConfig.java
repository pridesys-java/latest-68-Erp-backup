package com.pridesyserp.sl.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Configuration
@EnableJpaRepositories(basePackages = "com.pridesyserp.sl.jpa.repo") // scan repositories
@EntityScan(basePackages = "com.pridesyserp.sl.jpa.entity") // scan entities
public class SLModuleConfig {
	// No additional code needed. The annotations handle all scanning.
}
