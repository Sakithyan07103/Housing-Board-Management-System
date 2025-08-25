package com.sakithyan.finalprojet.HousingBoardManagementSystem.repository;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PolicyRepo extends JpaRepository<Policy, Integer> {
    List<Policy> findByPolicyStatusTrue();
}
