package com.sakithyan.finalprojet.HousingBoardManagementSystem.repository;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PolicyVoteRepo extends JpaRepository<PolicyVote, Integer> {
    boolean existsByPolicyPolicyIdAndResidentResidentId(int policyId, int residentId);

    List<PolicyVote> findByPolicyPolicyId(int policyId);
    long countByPolicyPolicyIdAndPolicyVoteTrue(int policyId);
    long countByPolicyPolicyIdAndPolicyVoteFalse(int policyId);
}
