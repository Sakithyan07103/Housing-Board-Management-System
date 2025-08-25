package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.VisitorDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.VisitorDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.VisitorMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VisitorServiceImpl {

    @Autowired
    private VisitorDAO visitorDAO;

    @Autowired
    private ResidentDAO residentDAO;

    @Autowired
    private VisitorMapper visitorMapper;

    public VisitorDTO insertVisitor(VisitorDTO visitorDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        Resident loggedInResident = residentDAO.findByResidentName(currentUsername);
        if (loggedInResident == null) {
            throw new ResidentDoesNotExist("Logged-in resident not found!");
        }

        Visitor visitor = visitorMapper.visitorDTOToVisitor(visitorDTO);

        visitor.setResident(loggedInResident);

        Visitor savedVisitor = visitorDAO.insertVisitor(visitor);

        return visitorMapper.visitorToVisitorDTO(savedVisitor);
    }


    public List<VisitorDTO> getVisitorsByResident() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        Resident loggedInResident = residentDAO.findByResidentName(currentUsername);
        if (loggedInResident == null) {
            throw new ResidentDoesNotExist("Logged-in resident not found!");
        }

        return visitorDAO.getVisitorsByResident(loggedInResident.getResidentId())
                .stream()
                .map(visitorMapper::visitorToVisitorDTO)
                .toList();
    }

    public List<VisitorDTO> getVisitorsByDate(LocalDate date) {
        return visitorDAO.getVisitorsByDate(date)
                .stream()
                .map(visitorMapper::visitorToVisitorDTO)
                .toList();
    }
}
