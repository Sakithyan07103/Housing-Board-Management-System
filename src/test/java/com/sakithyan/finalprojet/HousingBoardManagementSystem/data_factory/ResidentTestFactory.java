package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;

import java.time.LocalDate;

public class ResidentTestFactory {

    public static Resident createResident() {
        return Resident.builder()
                .residentId(1)
                .residentName("John Doe")
                .residentPassword("password123")
                .residentMail("john.doe@example.com")
                .residentPhoneNumber("9876543210")
                .gender("Male")
                .dateOfBirth(LocalDate.of(1990, 1, 1))
                .moveInDate(LocalDate.of(2022, 5, 10))
                .active(true)
                .build();
    }

    public static Resident createDefaultResident() {
        return null;
    }
}
