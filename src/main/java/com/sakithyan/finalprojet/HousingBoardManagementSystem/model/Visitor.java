package com.sakithyan.finalprojet.HousingBoardManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "visitor_id")
    private int visitorId;

    @Column(name = "name", nullable = false)
    private  String visitorName;

    @Column(name = "entry_time")
    private LocalDateTime visitorEntryTime;

    @Column(name = "exit_time")
    private LocalDateTime visitorExitTime;

    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;
}
