package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.residentvalidation.annotations.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResidentDTO {
    private int  residentId;

    @ValidName
    private String residentName;

    @ValidPassword
    private String residentPassword;

    @ValidEmail
    private String residentMail;

    @ValidPhone
    private String residentPhoneNumber;

    @ValidGender
    private String gender;
    private LocalDate dateOfBirth;
    private int residentFlatNum;
    private LocalDate moveInDate;
    private boolean active;
}
