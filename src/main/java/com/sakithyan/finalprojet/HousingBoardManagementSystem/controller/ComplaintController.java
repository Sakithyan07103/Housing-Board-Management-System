package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;


import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ComplaintDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ComplaintServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/complaints")
public class ComplaintController {

    @Autowired
    private ComplaintServiceImpl complaintService;

    @PostMapping("")
    public ResponseEntity<ComplaintDTO> addComplaint(@RequestBody ComplaintDTO complaintDTO) {

        return ResponseEntity.ok(complaintService.addComplaint(complaintDTO));
    }

    @GetMapping("")
    public ResponseEntity<List<ComplaintDTO>> getAllComplaints() {
        return ResponseEntity.ok(complaintService.viewAllComplaints());
    }

    @PutMapping("/{complaintId}/{status}")
    public ResponseEntity<ComplaintDTO> updateComplaintStatus(@PathVariable int complaintId,
                                                              @PathVariable String status) {

        return ResponseEntity.ok(complaintService.updateComplaintStatus(complaintId, status));
    }
}
