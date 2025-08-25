package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.flatexceptions.FlatDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.FlatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FlatDAO {

    @Autowired
    FlatRepo flatRepo;

    public Flat createFlat(Flat flat) {
        if (flat.getFlatBlock().isEmpty() || flat.getFlatBedroom() > 5 && flat.getFlatFloor() > 5) {
            throw new FlatDoesNotExist("bedroom or floor is more than the limit! ");
        }
        return flatRepo.save(flat);
    }

    public Flat findFlatByNum(int flatNum) {
        return flatRepo.findByFlatNum(flatNum);
    }

    public boolean existFlatNum(int flatNum) {
        return flatRepo.existsByFlatNum(flatNum);
    }

    public List<Flat> findByOccupiedTrue() {
        return flatRepo.findByResidentOccupiedTrue();
    }

    public Flat findFlatByResidentId(int residentId) {
        return flatRepo.findByResident_ResidentId(residentId).orElse(null);
    }
}
