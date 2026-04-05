package com.finance.dashboard.controller;

import com.finance.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService service;

    @GetMapping("/summary")
    public Map<String, Double> summary() {

        Map<String, Double> data = new HashMap<>();
        data.put("income", service.getTotalIncome());
        data.put("expense", service.getTotalExpense());
        data.put("balance", service.getBalance());

        return data;
    }
}