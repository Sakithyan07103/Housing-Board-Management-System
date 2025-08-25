package com.sakithyan.finalprojet.HousingBoardManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Flat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int flatNum;

    @Column(name = "block")
    private String flatBlock;

    @Column(name = "floor")
    private int flatFloor;

    @Column(name = "bedroom")
    private int flatBedroom;

    @Column(name = "occupied")
    private boolean residentOccupied;

    @ManyToOne
    @JoinColumn(name = "residentId")
    private Resident resident;
}
