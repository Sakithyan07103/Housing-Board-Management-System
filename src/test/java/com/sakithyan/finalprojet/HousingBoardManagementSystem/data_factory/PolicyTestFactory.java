package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;

import java.time.LocalDate;

public class PolicyTestFactory {

    public static Policy createPolicy() {

        Policy policy = Policy.builder()
                .policyId(1)
                .policyName("No Loud Music After 10 PM")
                .policyDescription("Ensure peace in the community.")
                .policyStatus(true)
                .policyCreatedDate(LocalDate.now())
                .policyTotalVotes(15)
                .build();

        return policy;
    }
}
