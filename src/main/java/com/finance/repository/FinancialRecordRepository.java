package com.finance.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.entity.FinancialRecord;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {
	
	List<FinancialRecord> findByType(String type);

	List<FinancialRecord> findByCategory(String category);

	List<FinancialRecord> findByDate(LocalDate date);

	Page<FinancialRecord> findAll(Pageable pageable);
	
	List<FinancialRecord> findByNotesContainingIgnoreCase(String keyword);
}
