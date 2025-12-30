package io.github.rurero202511.simplecashierapi.domain.model;

import io.github.rurero202511.simplecashierapi.domain.value.NoticeId;
import lombok.Value;

@Value
public class Notice {

    NoticeId noticeId;
    String text;

}
