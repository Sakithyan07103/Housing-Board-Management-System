package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyVoteDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.PolicyMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.PolicyVoteMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private  PolicyDAO policyDAO;

    @Autowired
    PolicyVoteDAO policyVoteDAO;

    @Autowired
    private  PolicyMapper policyMapper;

    @Autowired
    private PolicyVoteMapper policyVoteMapper;

    public PolicyDTO suggestPolicy(PolicyDTO policyDTO) {
        Policy policy = policyMapper.PolicyDTOToPolicy(policyDTO);
        policy.setPolicyCreatedDate(LocalDate.now());
        policy.setPolicyStatus(true);
        policy.setPolicyTotalVotes(0);
        return policyMapper.PolicyToPolicyDTO(policyDAO.savePolicy(policy));
    }

    public PolicyDTO updatePolicyStatus(int policyId, boolean status) {
        Policy policy = policyDAO.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + policyId));
        policy.setPolicyStatus(status);
        return policyMapper.PolicyToPolicyDTO(policyDAO.savePolicy(policy));
    }

    public PolicyVoteDTO updatePolicyVoteCount(int policyVoteId) {
        PolicyVote vote = policyVoteDAO.findById(policyVoteId)
                .orElseThrow(() -> new RuntimeException("Vote not found with id: " + policyVoteId));

        Policy policy = vote.getPolicy();

        long yesVotes = policyVoteDAO.countYesVotes(policy.getPolicyId());
        long noVotes = policyVoteDAO.countNoVotes(policy.getPolicyId());
        int totalVotes = (int) (yesVotes + noVotes);

        policy.setPolicyTotalVotes(totalVotes);
        policyDAO.savePolicy(policy);

        return policyVoteMapper.policyVoteTopolicyVoteDTO(vote);
    }

    public List<PolicyDTO> viewAllPolicies() {
        return policyMapper.PolicyListToPolicyDtoList(policyDAO.findAllPolicies());
    }

    public List<PolicyDTO> viewActivePolicies() {
        return policyMapper.PolicyListToPolicyDtoList(policyDAO.findActivePolicies());
    }
}
