package com.sakithyan.finalprojet.HousingBoardManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "policy_id")
    private int policyId;

    @Column(name = "policy_name", nullable = false)
    private String policyName;

    @Column(name = "descriptioni")
    private String policyDescription;

    @Column(name = "status")
    private boolean policyStatus;

    @Column(name = "created_date")
    private LocalDate policyCreatedDate;

    @Column(name = "total_votes")
    private int policyTotalVotes;
}
