package com.examly.springapp.controller;

import com.examly.springapp.model.Contract;
import com.examly.springapp.repository.ContractRepository;
import com.examly.springapp.repository.ProposalRepository;
import com.examly.springapp.service.ContractService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;
import java.util.Map;
@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    @Autowired
    private ContractService contractService;

    @Autowired
    private ProposalRepository proposalRepo;

    @Autowired
    private ContractRepository contractRepo;

    // ✅ Only CLIENTS can create contracts
    @PreAuthorize("hasRole('CLIENT')")
    @PostMapping
    public ResponseEntity<?> createContract(@Valid @RequestBody Contract contract) {
        if (contract.getProposalId() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Proposal Id must not be null"));
        }

        if (!proposalRepo.existsById(contract.getProposalId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Proposal not found with ID: " + contract.getProposalId()));
        }

        if (contractRepo.existsByProposalId(contract.getProposalId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Contract already exists for this proposal"));
        }

        if (contract.getEndDate() == null && contract.getStartDate() != null) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(contract.getStartDate());
            cal.add(Calendar.DAY_OF_MONTH, 30); 
            contract.setEndDate(cal.getTime());
        }

        if (contract.getPaymentAmount() == null) {
            contract.setPaymentAmount(100.0); 
        }

        if (contract.getPaymentTerms() == null || contract.getPaymentTerms().trim().isEmpty()) {
            contract.setPaymentTerms("Net 30"); 
        }

        Contract saved = contractService.createContract(contract);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ✅ Only ADMIN can view all contracts
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<?> getAllContracts() {
        return ResponseEntity.ok(contractService.getAllContracts());
    }

    // ✅ Contract parties (CLIENT/FREELANCER) or ADMIN can view specific contract
    @PreAuthorize("hasRole('CLIENT') or hasRole('FREELANCER') or hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<?> getContractById(@PathVariable Long id) {
        Contract contract = contractService.getContractById(id);
        if (contract != null) {
            return ResponseEntity.ok(contract);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Contract not found with ID: " + id));
        }
    }

    // ✅ Only ADMIN can update contracts
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateContract(@PathVariable Long id, @Valid @RequestBody Contract updatedContract) {
        Contract contract = contractService.updateContract(id, updatedContract);
        if (contract != null) {
            return ResponseEntity.ok(contract);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Contract not found with ID: " + id));
        }
    }

    // ✅ Only ADMIN can delete contracts
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteContract(@PathVariable Long id) {
        boolean deleted = contractService.deleteContract(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Contract deleted successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Contract not found with ID: " + id));
        }
    }
}