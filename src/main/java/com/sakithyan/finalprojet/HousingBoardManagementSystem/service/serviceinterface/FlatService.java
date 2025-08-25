package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.FlatDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;

import java.util.List;

public interface FlatService {
     FlatDTO createFlat(FlatDTO flatDTO);
     FlatDTO updateFlat(FlatDTO flatDTO);
     List<FlatDTO> getAllOccupiedFlats();
}
