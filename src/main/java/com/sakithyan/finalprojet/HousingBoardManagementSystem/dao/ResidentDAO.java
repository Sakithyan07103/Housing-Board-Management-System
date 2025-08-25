package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.InvalidResidentException;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ResidentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ResidentDAO {

    @Autowired
    ResidentRepo residentRepo;

    public Resident createResident(Resident resident) {
        if (resident.getResidentName().length() > 3 && resident.getResidentMail().contains("@")) {
            return residentRepo.save(resident);
        }
        throw new InvalidResidentException("Resident details is invalid!");
    }

    public Optional<Resident> findResidentById(int residentId) {
        return residentRepo.findById(residentId);
    }

    public boolean exitResidentById(int residentId) {
        return residentRepo.existsById(residentId);
    }

    public List<Resident> findAllResidents() {
        return residentRepo.findAll();
    }

    public void deleteResidentById(int residentId) {
         residentRepo.deleteById(residentId);
    }

    public boolean checkResidentExist(int residentId) {
        return residentRepo.existsById(residentId);
    }

    public Resident findByResidentName(String username) {
        return residentRepo.findByResidentName(username);
    }
}
