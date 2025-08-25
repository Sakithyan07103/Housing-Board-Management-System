package com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.complaintexceptions;

public class InvalidComplaintDetails extends RuntimeException {
    public InvalidComplaintDetails() {
        super("invalid complaint details");
    }

    public InvalidComplaintDetails(String message) {
        super(message);
    }
}
