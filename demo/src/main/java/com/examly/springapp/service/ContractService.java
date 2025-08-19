package com.examly.springapp.service;

import com.examly.springapp.model.Contract;
import com.examly.springapp.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContractService {

    @Autowired
    private ContractRepository contractRepository;

    // Check if contract already exists for a proposal
    public boolean existsByProposalId(Long proposalId) {
        return contractRepository.existsByProposalId(proposalId);
    }

    // Create a new contract
    public Contract createContract(Contract contract) {
        return contractRepository.save(contract);
    }

    // Get all contracts
    public List<Contract> getAllContracts() {
        return contractRepository.findAll();
    }

    // Get contract by ID
    public Contract getContractById(Long id) {
        Optional<Contract> optional = contractRepository.findById(id);
        return optional.orElse(null);
    }

    // Update contract
    public Contract updateContract(Long id, Contract updatedContract) {
        Optional<Contract> optional = contractRepository.findById(id);
        if (optional.isPresent()) {
            Contract existing = optional.get();
            existing.setStartDate(updatedContract.getStartDate());
            existing.setEndDate(updatedContract.getEndDate());
            existing.setPaymentAmount(updatedContract.getPaymentAmount());
            existing.setPaymentTerms(updatedContract.getPaymentTerms());
            return contractRepository.save(existing);
        }
        return null;
    }

    // Delete contract
    public boolean deleteContract(Long id) {
        Optional<Contract> optional = contractRepository.findById(id);
        if (optional.isPresent()) {
            contractRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
