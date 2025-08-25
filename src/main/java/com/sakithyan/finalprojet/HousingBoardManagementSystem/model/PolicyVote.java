package com.sakithyan.finalprojet.HousingBoardManagementSystem.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class PolicyVote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int policyVoteId;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;

    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;

    private boolean policyVote;
}
