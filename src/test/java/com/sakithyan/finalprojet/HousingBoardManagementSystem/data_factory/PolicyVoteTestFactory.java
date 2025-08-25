package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;

public class PolicyVoteTestFactory {

    public static PolicyVote createPolicyVote(Policy policy, Resident resident) {
        PolicyVote vote = PolicyVote.builder()
                .policyVoteId(1)
                .policy(policy)
                .resident(resident)
                .policyVote(true)
                .build();

        return vote;
    }
}
