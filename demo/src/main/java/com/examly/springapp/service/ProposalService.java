package com.examly.springapp.service;

import com.examly.springapp.model.Proposal;
import com.examly.springapp.repository.ProposalRepository;
import com.examly.springapp.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProposalService {

    @Autowired
    private ProposalRepository proposalRepository;

    @Autowired
    private ProjectRepository projectRepository;

    public Proposal createProposal(Proposal proposal) {
        return proposalRepository.save(proposal);
    }

    public List<Proposal> getAllProposals() {
        return proposalRepository.findAll();
    }

    public Optional<Proposal> getProposalById(Long id) {
        return proposalRepository.findById(id);
    }

    public Optional<Proposal> updateProposal(Long id, Proposal updatedProposal) {
        return proposalRepository.findById(id).map(existingProposal -> {
            existingProposal.setProjectId(updatedProposal.getProjectId());
            existingProposal.setFreelancerId(updatedProposal.getFreelancerId());
            existingProposal.setProposalText(updatedProposal.getProposalText());
            existingProposal.setBidAmount(updatedProposal.getBidAmount());
            existingProposal.setEstimatedDays(updatedProposal.getEstimatedDays());
            return proposalRepository.save(existingProposal);
        });
    }

    public boolean deleteProposal(Long id) {
        return proposalRepository.findById(id).map(proposal -> {
            proposalRepository.delete(proposal);
            return true;
        }).orElse(false);
    }

    public boolean existsByProjectIdAndFreelancerId(Long projectId, Long freelancerId) {
        return proposalRepository.existsByProjectIdAndFreelancerId(projectId, freelancerId);
    }
}
