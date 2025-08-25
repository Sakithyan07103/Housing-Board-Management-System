package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ComplaintDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ComplaintDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ComplaintMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    @Autowired
    private ComplaintDAO complaintDAO;

    @Autowired
    private ResidentDAO residentDAO;

    @Autowired
    private ComplaintMapper complaintMapper;

    public ComplaintDTO addComplaint(ComplaintDTO complaintDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Resident resident = residentDAO.findByResidentName(username);

        Complaint complaint = Complaint.builder()
                .resident(resident)
                .complaintTitle(complaintDTO.getComplaintTitle())
                .complaintDescription(complaintDTO.getComplaintDescription())
                .complaintDate(LocalDate.now())
                .complaintStatus(complaintDTO.getComplaintStatus())
                .build();


        Complaint savedComplaint = complaintDAO.addComplaint(complaint);
        return complaintMapper.complaintToComplaintDTO(savedComplaint);
    }

    public ComplaintDTO updateComplaintStatus(int complaintId, String newStatus) {
        Complaint complaint = complaintDAO.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        complaint.setComplaintStatus(newStatus);
        Complaint updatedComplaint = complaintDAO.updateComplaintStatus(complaint);
        return complaintMapper.complaintToComplaintDTO(updatedComplaint);
    }

    public List<ComplaintDTO> viewAllComplaints() {
        return complaintDAO.viewAllComplaints().stream()
                .map(complaintMapper::complaintToComplaintDTO)
                .toList();
    }
}
