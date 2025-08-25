package com.sakithyan.finalprojet.HousingBoardManagementSystem.repository;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResidentRepo extends JpaRepository<Resident, Integer> {
    Resident findByResidentName(String username);
}

