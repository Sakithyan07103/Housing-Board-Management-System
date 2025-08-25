package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;

import java.time.LocalDateTime;

public class VisitorTestFactory {

    public static Visitor createVisitor(Resident resident) {
        return Visitor.builder()
                .visitorId(1)
                .visitorName("Alic visitor")
                .visitorEntryTime(LocalDateTime.now().minusHours(1))
                .visitorExitTime(LocalDateTime.now())
                .resident(resident)
                .build();
    }
}
