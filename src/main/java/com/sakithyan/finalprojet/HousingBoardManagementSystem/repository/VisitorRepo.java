package com.sakithyan.finalprojet.HousingBoardManagementSystem.repository;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface VisitorRepo extends JpaRepository<Visitor, Integer> {
    List<Visitor> findByResidentResidentId(int residentId);

    @Query("SELECT v FROM Visitor v WHERE DATE(v.visitorEntryTime) = :date")
    List<Visitor> findByDate(@Param("date") LocalDate date);
}
