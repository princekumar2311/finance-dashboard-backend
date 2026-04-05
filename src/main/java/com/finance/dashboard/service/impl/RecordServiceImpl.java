package com.finance.dashboard.service.impl;

import com.finance.dashboard.model.FinancialRecord;
import com.finance.dashboard.repository.RecordRepository;
import com.finance.dashboard.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RecordServiceImpl implements RecordService {

    @Autowired
    private RecordRepository repo;

    @Override
    public FinancialRecord create(FinancialRecord record) {
        return repo.save(record);
    }

    @Override
    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
