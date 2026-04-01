package com.finance.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finance.entity.FinancialRecord;
import com.finance.security.AccessControl;
import com.finance.service.FinancialService;

@RestController
@RequestMapping("/records")
public class FinancialController {

    private final FinancialService service;

    public FinancialController(FinancialService service) {
        this.service = service;
    }

    // ✅ CREATE (ADMIN ONLY)
    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record,
                                 @RequestHeader String role) {

        AccessControl.checkAdmin(role);
        return service.create(record);
    }

    // ✅ GET ALL + FILTER (ALL ROLES)
    @GetMapping
    public Page<FinancialRecord> getAll(
            @RequestHeader String role,
            Pageable pageable,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String date) {

        AccessControl.checkViewer(role);

        if (type != null || category != null || date != null) {
            return new org.springframework.data.domain.PageImpl<>(
                    service.filter(type, category,
                    date != null ? java.time.LocalDate.parse(date) : null)
            );
        }

        return service.getAllWithPagination(pageable);
    }

    // ✅ UPDATE (ADMIN ONLY)
    @PutMapping("/{id}")
    public FinancialRecord update(@PathVariable Long id,
                                 @RequestBody FinancialRecord record,
                                 @RequestHeader String role) {

        AccessControl.checkAdmin(role);
        return service.update(id, record);
    }

    // ✅ DELETE (ADMIN ONLY)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id,
                       @RequestHeader String role) {

        AccessControl.checkAdmin(role);
        service.delete(id);
    }

    // ✅ SUMMARY (ANALYST + ADMIN)
    @GetMapping("/summary")
    public Map<String, Double> summary(
            @RequestHeader(required = false) String role,
            @RequestParam(required = false) String roleParam) {

        String finalRole = (role != null) ? role : roleParam;

        if (finalRole == null) {
            throw new RuntimeException("Role is required");
        }

        if (!(finalRole.equalsIgnoreCase("ANALYST") || finalRole.equalsIgnoreCase("ADMIN"))) {
            throw new RuntimeException("Unauthorized");
        }

        double income = service.getTotalIncome();
        double expense = service.getTotalExpense();

        Map<String, Double> response = new HashMap<>();
        response.put("totalIncome", income);
        response.put("totalExpense", expense);
        response.put("netBalance", income - expense);

        return response;
    }

    // ✅ CATEGORY-WISE SUMMARY
    @GetMapping("/summary/category")
    public Map<String, Double> categorySummary(@RequestHeader String role) {

        if (!(role.equalsIgnoreCase("ANALYST") || role.equalsIgnoreCase("ADMIN"))) {
            throw new RuntimeException("Unauthorized");
        }

        return service.getCategorySummary();
    }

    // ✅ MONTHLY TRENDS
    @GetMapping("/summary/monthly")
    public Map<String, Double> monthlySummary(@RequestHeader String role) {

        if (!(role.equalsIgnoreCase("ANALYST") || role.equalsIgnoreCase("ADMIN"))) {
            throw new RuntimeException("Unauthorized");
        }

        return service.getMonthlyTrends();
    }
    
    @GetMapping("/search")
    public List<FinancialRecord> search(
            @RequestHeader String role,
            @RequestParam String keyword) {

        AccessControl.checkViewer(role);
        return service.search(keyword);
    }
}