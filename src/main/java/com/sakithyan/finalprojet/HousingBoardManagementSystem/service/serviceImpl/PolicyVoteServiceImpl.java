package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyVoteDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.PolicyVoteMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface.PolicyVoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PolicyVoteServiceImpl implements PolicyVoteService {

    @Autowired
    private PolicyVoteDAO policyVoteDAO;

    @Autowired
    private PolicyDAO policyDAO;

    @Autowired
    private ResidentDAO residentDAO;

    @Autowired
    private PolicyVoteMapper policyVoteMapper;

    public PolicyVoteDTO voteForPolicy(PolicyVoteDTO policyVoteDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Resident resident = residentDAO.findByResidentName(username);


        if (policyVoteDAO.hasResidentVoted(policyVoteDTO.getPolicyId(), resident.getResidentId())) {
            throw new RuntimeException("Resident has already voted for this policy.");
        }

        Policy policy = policyDAO.findById(policyVoteDTO.getPolicyId())
                .orElseThrow(() -> new RuntimeException("No policy exists"));

        PolicyVote vote = PolicyVote.builder()
                .policy(policy)
                .resident(resident)
                .policyVote(policyVoteDTO.isPolicyVote())
                .build();

        PolicyVote savedVote = policyVoteDAO.saveVote(vote);

        policy.setPolicyTotalVotes(policy.getPolicyTotalVotes() + 1);
        policyDAO.savePolicy(policy);

        return policyVoteMapper.policyVoteTopolicyVoteDTO(savedVote);
    }

    public Map<String, Object> getPolicyVotingReport(int policyId) {
        long yesVotes = policyVoteDAO.countYesVotes(policyId);
        long noVotes = policyVoteDAO.countNoVotes(policyId);

        Map<String, Object> report = new HashMap<>();
        report.put("policyId", policyId);
        report.put("yesVotes", yesVotes);
        report.put("noVotes", noVotes);
        report.put("totalVotes", yesVotes + noVotes);

        return report;
    }
}
