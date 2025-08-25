package com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.visitorexceptions;

public class InvalidVisitorDetail extends RuntimeException {
    public InvalidVisitorDetail() {
        super("Invalid visitor details");
    }

    public InvalidVisitorDetail(String message) {
        super(message);
    }
}
