package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.complaintexceptions.InvalidComplaintDetails;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ComplaintRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ComplaintDAO {

    @Autowired
    private ComplaintRepo complaintRepo;

    public Complaint addComplaint(Complaint complaint) {
        String status = complaint.getComplaintStatus();

        if (complaint.getComplaintTitle() != null
                && complaint.getComplaintTitle().length() >= 10
                && complaint.getResident() != null
                && complaint.getResident().getResidentId() != 0
                && status != null
                && (status.equalsIgnoreCase("open")
                || status.equalsIgnoreCase("in progress")
                || status.equalsIgnoreCase("resolved"))) {
            return complaintRepo.save(complaint);
        }

        throw new InvalidComplaintDetails();
    }

    public Optional<Complaint> findById(int complaintId) {
        return complaintRepo.findById(complaintId);
    }

    public Complaint updateComplaintStatus(Complaint complaint) {
        if (complaint.getComplaintStatus().equals("open")
                || complaint.getComplaintStatus().equals("in progress")
                || complaint.getComplaintStatus().equals("resolved")) {
            return complaintRepo.save(complaint);
        } else {
            throw new InvalidComplaintDetails("Invalid complaint status, must be: open, in progress, resolved");
        }
    }
    public List<Complaint> viewAllComplaints() {
        return complaintRepo.findAll();
    }
}

