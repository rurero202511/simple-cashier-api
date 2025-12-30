package io.github.rurero202511.simplecashierapi.infrastructure.service;

import io.github.rurero202511.simplecashierapi.domain.service.DateTimeProvider;

import java.time.LocalDateTime;

/**
 * システム日時のProvider
 */
public class SystemDateTimeProvider implements DateTimeProvider {

    @Override
    public LocalDateTime now() {
        return LocalDateTime.now();
    }
}
