package com.examly.springapp.controller;

import com.examly.springapp.model.Proposal;
import com.examly.springapp.service.ProposalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/proposals")

public class ProposalController {

    @Autowired
    private ProposalService proposalService;

    @PostMapping
    public ResponseEntity<?> createProposal(@Valid @RequestBody Proposal proposal) {
        Proposal saved = proposalService.createProposal(proposal);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Proposal>> getAllProposals() {
        return ResponseEntity.ok(proposalService.getAllProposals());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProposalById(@PathVariable Long id) {
        return proposalService.getProposalById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404)
                        .body(Map.of("message", "Proposal not found with ID: " + id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProposal(@PathVariable Long id, @Valid @RequestBody Proposal updatedProposal) {
        Optional<Proposal> updated = proposalService.updateProposal(id, updatedProposal);
        if (updated.isPresent()) {
            return ResponseEntity.ok(updated.get());
        } else {
            return ResponseEntity.status(404)
                    .body(Map.of("message", "Proposal not found with ID: " + id));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProposal(@PathVariable Long id) {
        boolean deleted = proposalService.deleteProposal(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Proposal deleted successfully"));
        } else {
            return ResponseEntity.status(404)
                    .body(Map.of("message", "Proposal not found with ID: " + id));
        }
    }
}
