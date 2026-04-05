package com.finance.dashboard.service.impl;
import com.finance.dashboard.repository.RecordRepository;
import com.finance.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.finance.dashboard.model.FinancialRecord;
@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private RecordRepository repo;

    @Override
    public double getTotalIncome() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equalsIgnoreCase("income"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    @Override
    public double getTotalExpense() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equalsIgnoreCase("expense"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    @Override
    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }
}