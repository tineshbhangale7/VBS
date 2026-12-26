package com.vbs.demo.controller;

import com.vbs.demo.dto.ReportRequest;
import com.vbs.demo.dto.ReportStatusRequest;
import com.vbs.demo.models.Transaction;
import com.vbs.demo.models.TransactionReport;
import com.vbs.demo.models.History;
import com.vbs.demo.models.User;
import com.vbs.demo.repositories.HistoryRepo;
import com.vbs.demo.repositories.TransactionReportRepo;
import com.vbs.demo.repositories.TransactionRepo;
import com.vbs.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class TransactionReportController {
    @Autowired
    UserRepo userRepo;

    @Autowired
    TransactionRepo transactionRepo;

    @Autowired
    TransactionReportRepo reportRepo;

    @Autowired
    HistoryRepo historyRepo;

    @GetMapping("/reports")
    public List<TransactionReport> getReports() {
        return reportRepo.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @PutMapping("/reports/{id}/status")
    public ResponseEntity<String> updateReportStatus(@PathVariable int id,
                                                     @RequestBody ReportStatusRequest request) {
        if (request.getStatus() == null || request.getAdminId() <= 0 || !(request.getStatus().equals("OPEN")
                || request.getStatus().equals("UNDER_REVIEW") || request.getStatus().equals("RESOLVED"))) {
            return ResponseEntity.badRequest().body("Choose Open, Under Review, or Resolved.");
        }

        TransactionReport report = reportRepo.findById(id).orElse(null);
        if (report == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Report not found.");
        }

        String oldStatus = report.getStatus();
        if (oldStatus.equals(request.getStatus())) {
            return ResponseEntity.ok("Report is already " + oldStatus.replace('_', ' ') + ".");
        }

        report.setStatus(request.getStatus());
        reportRepo.save(report);

        User admin = userRepo.findById(request.getAdminId()).orElse(null);
        String adminUsername = admin == null ? "Unknown user" : admin.getUsername();
        User customer = userRepo.findById(report.getUserId()).orElse(null);
        String customerUsername = customer == null ? "Unknown user" : customer.getUsername();

        History history = new History();
        history.setDescription("Admin " + adminUsername + " (ID: " + request.getAdminId()
                + ") changed report VBS-R" + report.getId() + " for user " + customerUsername
                + " (ID: " + report.getUserId() + ") from " + oldStatus.replace('_', ' ')
                + " to " + request.getStatus().replace('_', ' '));
        historyRepo.save(history);

        return ResponseEntity.ok("Report status updated.");
    }

    @PostMapping("/reports")
    public ResponseEntity<String> report(@RequestBody ReportRequest request) {
        if (request.getUserId() <= 0 || request.getTransactionId() <= 0
                || request.getReason() == null || request.getReason().isBlank()
                || request.getReason().length() > 500) {
            return ResponseEntity.badRequest().body("Choose a transaction and enter a reason (up to 500 characters).");
        }

        if (!userRepo.existsById(request.getUserId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer account not found.");
        }

        Transaction transaction = transactionRepo.findById(request.getTransactionId()).orElse(null);
        if (transaction == null || transaction.getUserId() != request.getUserId()) {
            return ResponseEntity.badRequest().body("That transaction does not belong to this account.");
        }

        TransactionReport report = new TransactionReport();
        report.setUserId(request.getUserId());
        report.setTransactionId(request.getTransactionId());
        report.setReason(request.getReason().trim());
        reportRepo.save(report);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Report submitted. Reference: VBS-R" + report.getId());
    }
}
