package com.sakithyan.finalprojet.HousingBoardManagementSystem.repository;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepo extends JpaRepository<Complaint, Integer> {
}
