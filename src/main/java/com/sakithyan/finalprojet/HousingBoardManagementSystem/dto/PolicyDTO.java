package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyDTO {
    private int policyId;
    private String policyName;
    private String policyDescription;
    private boolean policyStatus;
    private LocalDate policyCreatedDate;
    private int policyTotalVotes;
}
