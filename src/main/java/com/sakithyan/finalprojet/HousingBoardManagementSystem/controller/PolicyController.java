package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.PolicyServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/policy")
public class PolicyController {

    @Autowired
    private PolicyServiceImpl policyService;

    @PostMapping("")
    public ResponseEntity<PolicyDTO> suggestPolicy(@RequestBody PolicyDTO policyDTO) {
        return ResponseEntity.ok(policyService.suggestPolicy(policyDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PolicyDTO> updatePolicyStatus(@PathVariable int id, @RequestParam boolean status) {
        return ResponseEntity.ok(policyService.updatePolicyStatus(id, status));
    }

    @GetMapping
    public ResponseEntity<List<PolicyDTO>> viewAllPolicies() {
        return ResponseEntity.ok(policyService.viewAllPolicies());
    }

    @GetMapping("/active")
    public ResponseEntity<List<PolicyDTO>> viewActivePolicies() {
        return ResponseEntity.ok(policyService.viewActivePolicies());
    }

    @PutMapping("/count/{policyVoteId}")
    public ResponseEntity<PolicyVoteDTO> updatePolicyVoteCount(@PathVariable int policyVoteId ) {
        return ResponseEntity.ok(policyService.updatePolicyVoteCount(policyVoteId));
    }
}
