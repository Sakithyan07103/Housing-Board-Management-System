package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.PolicyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PolicyDAO {

    @Autowired
    PolicyRepo policyRepo;

    public Policy savePolicy(Policy policy) {
        if (policy.getPolicyName().length() < 3 && policy.getPolicyDescription().length() < 5 && policy.getPolicyId() == 0) {
            throw new RuntimeException("invalid policy details");
        }

        return policyRepo.save(policy);
    }

    public Optional<Policy> findById(int policyId) {
        return policyRepo.findById(policyId);
    }

    public List<Policy> findAllPolicies() {
        return policyRepo.findAll();
    }

    public List<Policy> findActivePolicies() {
        return policyRepo.findByPolicyStatusTrue();
    }
}
