package io.github.rurero202511.simplecashierapi.domain.value


import spock.lang.Shared
import spock.lang.Specification
import spock.lang.Unroll

import java.time.LocalDateTime

@Unroll
class NoticePublishedDateTimeTest extends Specification {

    @Shared
    LocalDateTime dateTimeNow = LocalDateTime.of(
            2025,
            12,
            30,
            12,
            0,
            0
    )

    def "NoticePublishedDateTime - 正常系 - #summary"() {
        when:
        def actual = new NoticePublishedDateTime(dateTime, dateTimeNow)

        then:
        actual.getValue() == dateTime

        where:
        dateTime                                   || summary
        dateTimeNow                                || "現在日時と同値"
        LocalDateTime.of(2025, 12, 30, 11, 59, 59) || "現在日時の1秒前"
        LocalDateTime.of(2025, 12, 29, 12, 0, 0)   || "現在日時の1日前"
    }

    def "NoticePublishedDateTime - 異常系 - Null"() {
        when:
        new NoticePublishedDateTime(null, dateTimeNow)

        then:
        def e = thrown(NullPointerException)
        e.getMessage() == "NoticePublishedDateTime must be NonNull."
    }

    def "NoticePublishedDateTime - 異常系 - 未来日時 - #summary"() {
        when:
        new NoticePublishedDateTime(dateTime, dateTimeNow)

        then:
        def e = thrown(IllegalArgumentException)
        e.getMessage() == "NoticePublishedDateTime must not be a future DateTime."

        where:
        dateTime                                 || summary
        LocalDateTime.of(2025, 12, 30, 12, 0, 1) || "現在日時の1秒後"
        LocalDateTime.of(2025, 12, 30, 12, 0, 1) || "現在日時の1日後"
    }
}
