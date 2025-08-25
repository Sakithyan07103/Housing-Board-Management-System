package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;

import java.util.Map;

public interface PolicyVoteService {
    public PolicyVoteDTO voteForPolicy(PolicyVoteDTO policyVoteDTO);
    public Map<String, Object> getPolicyVotingReport(int policyId);
}
