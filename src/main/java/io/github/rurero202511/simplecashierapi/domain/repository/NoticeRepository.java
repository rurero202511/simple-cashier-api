package io.github.rurero202511.simplecashierapi.domain.repository;

import io.github.rurero202511.simplecashierapi.domain.model.Notice;

import java.util.List;

public interface NoticeRepository {

    List<Notice> fetchAllNotice();
}
