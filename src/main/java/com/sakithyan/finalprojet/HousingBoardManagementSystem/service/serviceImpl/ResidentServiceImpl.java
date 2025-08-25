package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.FlatDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ResidentDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.flatexceptions.FlatDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentAlreadyExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ResidentMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface.ResidentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResidentServiceImpl implements ResidentService {

    @Autowired
    ResidentDAO residentDAO;

    @Autowired
    FlatDAO flatDAO;

    @Autowired
    ResidentMapper residentMapper;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    MyResidentDetailService myResidentDetailService;

    public ResidentDTO createResident(ResidentDTO residentDTO) {
        if (residentDAO.checkResidentExist(residentDTO.getResidentId())) {
            throw new ResidentAlreadyExist("This resident already exist! ");
        }

        Resident resident = residentMapper.ResidentDTOToResident(residentDTO);

        resident.setResidentPassword(passwordEncoder.encode(resident.getResidentPassword()));
        Resident saveResident = residentDAO.createResident(resident);

        return residentMapper.ResidentToResidentDTO(saveResident);
    }

    @Override
    public List<ResidentDTO> findAllResidents() {
        List<Resident> residentList = residentDAO.findAllResidents();
        List<ResidentDTO> residentDTOsList = new ArrayList<>();

        for (Resident resident : residentList) {
            ResidentDTO residentDTO = residentMapper.ResidentToResidentDTO(resident);
            residentDTOsList.add(residentDTO);
        }
        return residentDTOsList;
    }

    @Override
    public ResidentDTO updateResidentDetails(ResidentDTO residentDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        // Find logged-in resident
        Resident loggedInResident = residentDAO.findByResidentName(currentUsername);
        if (loggedInResident == null) {
            throw new ResidentDoesNotExist("Logged-in resident not found!");
        }

        // Update basic details
        loggedInResident.setResidentMail(residentDTO.getResidentMail());
        loggedInResident.setResidentPhoneNumber(residentDTO.getResidentPhoneNumber());
        loggedInResident.setGender(residentDTO.getGender());
        loggedInResident.setDateOfBirth(residentDTO.getDateOfBirth());
        loggedInResident.setMoveInDate(residentDTO.getMoveInDate());
        loggedInResident.setActive(residentDTO.isActive());

        // 🚨 Username change (DISALLOWED – for security)
        if (residentDTO.getResidentName() != null
                && !residentDTO.getResidentName().isBlank()
                && !residentDTO.getResidentName().equals(loggedInResident.getResidentName())) {
            throw new IllegalArgumentException("Username change is not allowed!");
        }

        // Password change (re-authenticate)
        if (residentDTO.getResidentPassword() != null && !residentDTO.getResidentPassword().isBlank()) {
            loggedInResident.setResidentPassword(passwordEncoder.encode(residentDTO.getResidentPassword()));

            // refresh authentication with new password
            Authentication newAuth = new UsernamePasswordAuthenticationToken(
                    loggedInResident.getResidentName(),
                    residentDTO.getResidentPassword(),
                    authentication.getAuthorities()  // keep same roles
            );
            SecurityContextHolder.getContext().setAuthentication(newAuth);
        }

        // Update flat (if provided)
        if (residentDTO.getResidentFlatNum() > 0) {
            Flat flat = flatDAO.findFlatByNum(residentDTO.getResidentFlatNum());
            loggedInResident.setFlat(flat);
        } else {
            loggedInResident.setFlat(null);
        }

        Resident updatedResident = residentDAO.createResident(loggedInResident);
        return residentMapper.ResidentToResidentDTO(updatedResident);
    }


    @Override
    public void removeResident() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Resident loggedInResident = residentDAO.findByResidentName(username);
        if (loggedInResident == null) {
            throw new ResidentDoesNotExist("Logged-in resident not found!");
        }

        Flat flat = flatDAO.findFlatByResidentId(loggedInResident.getResidentId());
        if (flat != null) {
            flat.setResident(null);
            flat.setResidentOccupied(false);
            flatDAO.createFlat(flat);
        }

        residentDAO.deleteResidentById(loggedInResident.getResidentId());
    }

    @Override
    public ResidentDTO updateFlatResident(int newFlatNum) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Resident loggedInResident = residentDAO.findByResidentName(username);
        if (loggedInResident == null) {
            throw new ResidentDoesNotExist("Logged-in resident not found!");
        }

        if (!flatDAO.existFlatNum(newFlatNum)) {
            throw new FlatDoesNotExist("Flat does not exist!");
        }

        Flat flat = flatDAO.findFlatByNum(newFlatNum);
        loggedInResident.setFlat(flat);
        loggedInResident.setActive(true);

        Resident updatedResident = residentDAO.createResident(loggedInResident);
        return residentMapper.ResidentToResidentDTO(updatedResident);
    }

}
