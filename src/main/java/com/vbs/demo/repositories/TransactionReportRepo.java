package com.vbs.demo.repositories;

import com.vbs.demo.models.TransactionReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionReportRepo extends JpaRepository<TransactionReport, Integer> {
    List<TransactionReport> findAll(Sort sort);
}
