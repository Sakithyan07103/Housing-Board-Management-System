package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;

import java.time.LocalDate;

public class ComplaintTestFactory {

    public static Complaint createComplaint(Resident resident) {

        return Complaint.builder()
                .complaintId(1)
                .resident(resident)
                .complaintTitle("Broken Street Light")
                .complaintDescription("Street light near Block A is not working.")
                .complaintDate(LocalDate.now())
                .complaintStatus("open")
                .build();
    }
}
