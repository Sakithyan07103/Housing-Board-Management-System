package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyVoteDTO {
    private int policyVoteId;
    private int policyId;
    private int residentId;
    private boolean policyVote;
}
