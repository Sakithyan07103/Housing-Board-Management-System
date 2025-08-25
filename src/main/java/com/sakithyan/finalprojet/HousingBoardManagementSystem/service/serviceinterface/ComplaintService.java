package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceinterface;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ComplaintDTO;

import java.util.List;

public interface ComplaintService {
     ComplaintDTO addComplaint(ComplaintDTO complaintDTO);
     ComplaintDTO updateComplaintStatus(int complaintId, String newStatus);
     List<ComplaintDTO> viewAllComplaints();
}
