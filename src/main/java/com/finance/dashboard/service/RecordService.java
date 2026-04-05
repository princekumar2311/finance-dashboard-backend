package com.finance.dashboard.service;
import com.finance.dashboard.model.FinancialRecord;

import java.util.List;

public interface RecordService {
    FinancialRecord create(FinancialRecord record);
    List<FinancialRecord> getAll();
    void delete(Long id);
}