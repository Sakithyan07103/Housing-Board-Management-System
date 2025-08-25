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
public class Resident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resident_id")
    private int  residentId;

    @Column(name = "name", nullable = false)
    private String residentName;

    @Column(name = "password", nullable = false)
    private String residentPassword;

    @Column(name = "mail", nullable = false)
    private String residentMail;

    @Column(name = "ph_num", nullable = false)
    private String residentPhoneNumber;

    @Column(name = "gender")
    private String gender;

    @Column(name = "dob")
    private LocalDate dateOfBirth;

    @ManyToOne
    @JoinColumn(name = "flatNum")
    private Flat flat;

    @Column(name = "moved_in")
    private LocalDate moveInDate;

    @Column(name = "active")
    private boolean active;
}
