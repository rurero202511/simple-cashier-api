package io.github.rurero202511.simplecashierapi.domain.value


import spock.lang.Specification
import spock.lang.Unroll

@Unroll
class NoticeIdTest extends Specification {

    def "NoticeId - 正常系"() {
        given:
        def id = 1

        when:
        def actual = new NoticeId(id)

        then:
        actual.getValue() == id
    }

    def "NoticeId - 異常系 - 0以下"() {
        when:
        new NoticeId(id)

        then:
        def e = thrown(IllegalArgumentException)
        e.getMessage() == "NoticeId must be positive."

        where:
        id | _
        0  | _
        -1 | _
    }
}
