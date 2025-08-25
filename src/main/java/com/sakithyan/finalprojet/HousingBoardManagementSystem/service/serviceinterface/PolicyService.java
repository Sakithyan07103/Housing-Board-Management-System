package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface;


import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;

import java.util.List;

public interface PolicyService {
     PolicyDTO suggestPolicy(PolicyDTO policyDTO);
     PolicyDTO updatePolicyStatus(int policyId, boolean status);
     PolicyVoteDTO updatePolicyVoteCount(int policyVoteId);
     List<PolicyDTO> viewAllPolicies();
     List<PolicyDTO> viewActivePolicies();
}
