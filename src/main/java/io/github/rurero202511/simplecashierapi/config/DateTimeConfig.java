package io.github.rurero202511.simplecashierapi.config;

import io.github.rurero202511.simplecashierapi.domain.service.DateTimeProvider;
import io.github.rurero202511.simplecashierapi.infrastructure.service.SystemDateTimeProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DateTimeConfig {

    @Bean
    DateTimeProvider dateTimeProvider() {
        return new SystemDateTimeProvider();
    }
}
