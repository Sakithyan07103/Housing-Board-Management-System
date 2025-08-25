package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VisitorDTO {
    private int visitorId;
    private String visitorName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime visitorEntryTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime visitorExitTime;
    private int visitorResidentId;
}
