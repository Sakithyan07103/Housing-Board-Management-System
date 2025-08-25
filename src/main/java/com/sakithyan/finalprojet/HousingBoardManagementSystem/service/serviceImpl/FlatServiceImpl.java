package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.FlatDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.FlatDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.flatexceptions.FlatDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.FlatMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface.FlatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlatServiceImpl implements FlatService {

    @Autowired
    private FlatDAO flatDAO;

    @Autowired
    private ResidentDAO residentDAO;

    @Autowired
    private FlatMapper flatMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public FlatDTO createFlat(FlatDTO flatDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Resident resident = residentDAO.findByResidentName(username);

        Flat flat = flatMapper.flatDTOToFlat(flatDTO);
        flat.setResident(resident);
        flat.setResidentOccupied(true);

        Flat createdFlat = flatDAO.createFlat(flat);
        return flatMapper.flatToFlatDto(createdFlat);
    }

    @Override
    public FlatDTO updateFlat(FlatDTO flatDTO) {
        Flat existingFlat = flatDAO.findFlatByNum(flatDTO.getFlatNum());
        if (existingFlat == null) {
            throw new FlatDoesNotExist("This flat number does not exist!");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Resident loggedInResident = residentDAO.findByResidentName(username);
        if (loggedInResident == null) {
            throw new ResidentDoesNotExist("Logged-in resident not found!");
        }

        if (flatDTO.getFlatResidentId() != 0) {
            if (flatDTO.getFlatResidentId() != loggedInResident.getResidentId()) {
                throw new SecurityException("You are not authorized to update this flat for another resident!");
            }

            existingFlat.setResident(loggedInResident);
            existingFlat.setResidentOccupied(true);
        } else {
            existingFlat.setResident(null);
            existingFlat.setResidentOccupied(false);
        }

        existingFlat.setFlatBlock(flatDTO.getFlatBlock());
        existingFlat.setFlatFloor(flatDTO.getFlatFloor());
        existingFlat.setFlatBedroom(flatDTO.getFlatBedroom());

        Flat updatedFlat = flatDAO.createFlat(existingFlat);
        return flatMapper.flatToFlatDto(updatedFlat);
    }

    @Override
    public List<FlatDTO> getAllOccupiedFlats() {
        return flatDAO.findByOccupiedTrue()
                .stream()
                .map(flatMapper::flatToFlatDto)
                .toList();
    }
}
