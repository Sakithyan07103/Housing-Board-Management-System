package com.sakithyan.finalprojet.HousingBoardManagementSystem.repository;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FlatRepo extends JpaRepository<Flat, String> {
    Flat findByFlatNum(int flatName);

    boolean existsByFlatNum(int flatName);

    List<Flat> findByResidentOccupiedTrue();
    Optional<Flat> findByResident_ResidentId(int residentId);

}
