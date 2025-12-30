package io.github.rurero202511.simplecashierapi.domain.service;

import java.time.LocalDateTime;

/**
 * 日時のProviderのInterface
 */
public interface DateTimeProvider {

    LocalDateTime now();
}
