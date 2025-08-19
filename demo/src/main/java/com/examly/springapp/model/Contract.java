package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.Date;

@Entity
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Proposal ID is required")
    private Long proposalId;

    @Temporal(TemporalType.DATE)
    @NotNull(message = "Start date is required")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    private Date endDate; // Removed @NotNull

    @NotNull(message = "Payment terms are required")
    private String paymentTerms;

    private Double paymentAmount; // Removed @NotNull

    public Contract() {}

    public Contract(Long proposalId, Date startDate, Date endDate, String paymentTerms, Double paymentAmount) {
        this.proposalId = proposalId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.paymentTerms = paymentTerms;
        this.paymentAmount = paymentAmount;
    }

    // Getters and setters remain unchanged
    public Long getId() { return id; }

    public Long getProposalId() { return proposalId; }
    public void setProposalId(Long proposalId) { this.proposalId = proposalId; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getPaymentTerms() { return paymentTerms; }
    public void setPaymentTerms(String paymentTerms) { this.paymentTerms = paymentTerms; }

    public Double getPaymentAmount() { return paymentAmount; }
    public void setPaymentAmount(Double paymentAmount) { this.paymentAmount = paymentAmount; }
}