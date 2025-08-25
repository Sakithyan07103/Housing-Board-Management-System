package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;


import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations.ValidBedroom;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations.ValidBlock;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.validation.flatvalidation.annotations.ValidFloor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlatDTO {
    private int flatNum;
    @ValidBlock
    private String flatBlock;

    @ValidFloor
    private int flatFloor;

    @ValidBedroom
    private int flatBedroom;
    private boolean residentOccupied;
    private int flatResidentId;
}
