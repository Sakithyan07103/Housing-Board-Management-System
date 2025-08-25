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
@NoArgsConstructor
@AllArgsConstructor
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int complaintId;

    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;

    @Column(name = "title", nullable = false)
    private String complaintTitle;

    @Column(name = "description")
    private String complaintDescription;

    @Column(name = "date")
    private LocalDate complaintDate;

    @Column(name = "status")
    private String complaintStatus;
}
