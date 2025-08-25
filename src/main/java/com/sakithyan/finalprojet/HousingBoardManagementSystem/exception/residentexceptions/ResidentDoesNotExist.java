package com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions;

public class ResidentDoesNotExist extends RuntimeException {
    public ResidentDoesNotExist() {
        super("Invalid visitor details");
    }

    public ResidentDoesNotExist(String message) {
        super(message);
    }
}
