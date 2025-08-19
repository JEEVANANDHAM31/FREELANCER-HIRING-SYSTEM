package com.examly.springapp.repository;

import com.examly.springapp.model.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProposalRepository extends JpaRepository<Proposal, Long> {
    boolean existsByProjectIdAndFreelancerId(Long projectId, Long freelancerId);

    Optional<Proposal> findByProjectIdAndFreelancerId(Long projectId, Long freelancerId);
}
