package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;

public class FlatTestFactory {

    public static Flat createFlat(Resident resident) {
        return Flat.builder()
                .flatNum(101)
                .flatBlock("A")
                .flatFloor(2)
                .flatBedroom(3)
                .residentOccupied(true)
                .resident(resident)
                .build();
    }

    public static Flat createDefaultFlat() {
        return null;
    }
}
