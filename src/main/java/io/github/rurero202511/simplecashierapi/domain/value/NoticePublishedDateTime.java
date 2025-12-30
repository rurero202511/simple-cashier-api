package io.github.rurero202511.simplecashierapi.domain.value;

import jakarta.annotation.Nonnull;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * お知らせの掲載日時
 */
@Value
public class NoticePublishedDateTime {

    @Nonnull
    LocalDateTime value;

    public NoticePublishedDateTime(@Nonnull final LocalDateTime noticePublishedDateTimeValue,
                                   @Nonnull final LocalDateTime nowForCheck) {

        Objects.requireNonNull(
                noticePublishedDateTimeValue,
                "NoticePublishedDateTime must be NonNull."
        );

        Optional.of(noticePublishedDateTimeValue)
                .filter(v -> !v.isAfter(nowForCheck))
                .orElseThrow(() -> new IllegalArgumentException("NoticePublishedDateTime must not be a future DateTime."));

        this.value = noticePublishedDateTimeValue;
    }
}
