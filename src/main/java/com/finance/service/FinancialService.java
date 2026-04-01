package com.finance.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.finance.entity.FinancialRecord;
import com.finance.exception.ResourceNotFoundException;
import com.finance.repository.FinancialRecordRepository;

@Service
public class FinancialService {

    private final FinancialRecordRepository repo;

    public FinancialService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    // ✅ CREATE (WITH VALIDATION)
    public FinancialRecord create(FinancialRecord record) {

        if (record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        if (record.getType() == null || record.getType().isEmpty()) {
            throw new RuntimeException("Type is required");
        }

        return repo.save(record);
    }

    // ✅ GET ALL
    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    // ✅ UPDATE
    public FinancialRecord update(Long id, FinancialRecord updatedRecord) {

        FinancialRecord existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));

        if (updatedRecord.getAmount() <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        existing.setAmount(updatedRecord.getAmount());
        existing.setType(updatedRecord.getType());
        existing.setCategory(updatedRecord.getCategory());
        existing.setDate(updatedRecord.getDate());
        existing.setNotes(updatedRecord.getNotes());

        return repo.save(existing);
    }

    // ✅ DELETE
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Record not found with id: " + id);
        }
        repo.deleteById(id);
    }

    // ✅ FILTER (IMPROVED)
    public List<FinancialRecord> filter(String type, String category, LocalDate date) {

        if (type != null) {
            return repo.findByType(type);
        }

        if (category != null) {
            return repo.findByCategory(category);
        }

        if (date != null) {
            return repo.findByDate(date);
        }

        return repo.findAll();
    }

    // ✅ TOTAL INCOME
    public double getTotalIncome() {
        return repo.findAll().stream()
                .filter(r -> "income".equalsIgnoreCase(r.getType()))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    // ✅ TOTAL EXPENSE
    public double getTotalExpense() {
        return repo.findAll().stream()
                .filter(r -> "expense".equalsIgnoreCase(r.getType()))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    // ✅ CATEGORY-WISE SUMMARY
    public Map<String, Double> getCategorySummary() {

        List<FinancialRecord> records = repo.findAll();
        Map<String, Double> summary = new HashMap<>();

        for (FinancialRecord r : records) {
            summary.put(
                r.getCategory(),
                summary.getOrDefault(r.getCategory(), 0.0) + r.getAmount()
            );
        }

        return summary;
    }

    // ✅ MONTHLY TRENDS
    public Map<String, Double> getMonthlyTrends() {

        List<FinancialRecord> records = repo.findAll();
        Map<String, Double> trends = new HashMap<>();

        for (FinancialRecord r : records) {
            String month = r.getDate().getMonth().toString();

            trends.put(
                month,
                trends.getOrDefault(month, 0.0) + r.getAmount()
            );
        }

        return trends;
    }

    public Page<FinancialRecord> getAllWithPagination(Pageable pageable) {
        return repo.findAll(pageable);
    }
    
    public List<FinancialRecord> search(String keyword) {
        return repo.findByNotesContainingIgnoreCase(keyword);
    }
}