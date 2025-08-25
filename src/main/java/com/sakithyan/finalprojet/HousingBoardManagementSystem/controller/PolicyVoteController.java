package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.PolicyVoteServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/policy-votes")
public class PolicyVoteController {

    @Autowired
    private PolicyVoteServiceImpl policyVoteService;

    @PostMapping("")
    public ResponseEntity<PolicyVoteDTO> voteForPolicy(@RequestBody PolicyVoteDTO policyVoteDTO) {

        return ResponseEntity.ok(policyVoteService.voteForPolicy(policyVoteDTO));
    }

    @GetMapping("/{policyId}")
    public ResponseEntity<Map<String, Object>> getPolicyVotingReport(@PathVariable int policyId) {

        return ResponseEntity.ok(policyVoteService.getPolicyVotingReport(policyId));
    }
}
