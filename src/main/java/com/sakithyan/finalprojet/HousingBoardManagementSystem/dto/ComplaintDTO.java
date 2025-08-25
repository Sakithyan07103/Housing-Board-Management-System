package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintDTO {
    private int complaintId;
    private int residentId;
    private String complaintTitle;
    private String complaintDescription;
    private LocalDate complaintDate;
    private String complaintStatus;
}
