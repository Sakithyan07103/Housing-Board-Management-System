package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.PolicyVoteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PolicyVoteDAO {
    @Autowired
    private PolicyVoteRepo policyVoteRepo;

    public PolicyVote saveVote(PolicyVote policyVote) {
        return policyVoteRepo.save(policyVote);
    }

    public Optional<PolicyVote> findById(int policyId) {
        return policyVoteRepo.findById(policyId);
    }

    public boolean hasResidentVoted(int policyId, int residentId) {
        return policyVoteRepo.existsByPolicyPolicyIdAndResidentResidentId(policyId, residentId);
    }

    public List<PolicyVote> getVotesByPolicy(int policyId) {
        return policyVoteRepo.findByPolicyPolicyId(policyId);
    }

    public long countYesVotes(int policyId) {
        return policyVoteRepo.countByPolicyPolicyIdAndPolicyVoteTrue(policyId);
    }

    public long countNoVotes(int policyId) {
        return policyVoteRepo.countByPolicyPolicyIdAndPolicyVoteFalse(policyId);
    }
}
