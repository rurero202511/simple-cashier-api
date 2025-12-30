package io.github.rurero202511.simplecashierapi.domain.value;

import lombok.Value;

import java.util.Optional;

/**
 * お知らせID
 */
@Value
public class NoticeId {

    int value;

    public NoticeId(final int value) {

        Optional.of(value)
                .filter(i -> i > 0)
                .orElseThrow(() -> new IllegalArgumentException("NoticeId must be positive."));

        this.value = value;
    }
}
