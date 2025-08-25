package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;


import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.visitorexceptions.InvalidVisitorDetail;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.VisitorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class VisitorDAO {

    @Autowired
    VisitorRepo visitorRepo;

    public Visitor insertVisitor(Visitor visitor) {
        if (visitor.getVisitorName() == null || visitor.getVisitorName().length() <= 3
                || visitor.getVisitorEntryTime() == null || visitor.getResident() == null) {
            throw new InvalidVisitorDetail("Visitor details are invalid!");
        }
        return visitorRepo.save(visitor);
    }
    public List<Visitor> getVisitorsByResident(int residentId) {
        return visitorRepo.findByResidentResidentId(residentId);
    }

    public List<Visitor> getVisitorsByDate(LocalDate date) {
        return visitorRepo.findByDate(date);
    }
}
