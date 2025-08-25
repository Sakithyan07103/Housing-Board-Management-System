package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ResidentDTO;

import java.util.List;

public interface ResidentService {
     ResidentDTO createResident(ResidentDTO residentDTO);
     List<ResidentDTO> findAllResidents();
     ResidentDTO updateResidentDetails(ResidentDTO residentDTO);
     void removeResident();
     ResidentDTO updateFlatResident(int newFlatNum);
}
