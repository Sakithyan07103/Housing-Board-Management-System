package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ComplaintTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ComplaintRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class ComplaintDAOTest {

    @Mock
    ComplaintRepo complaintRepo;

    @InjectMocks
    ComplaintDAO complaintDAO;

    Complaint complaint;

    Resident resident;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        resident = Resident.builder()
                .residentId(1)
                .residentName("saki")
                .build();

        complaint = ComplaintTestFactory.createComplaint(resident);
    }

    @Test
    void test_AddComplaint_Success() {
        when(complaintRepo.save(complaint)).thenReturn(complaint);
        Complaint result = complaintDAO.addComplaint(complaint);
        assertNotNull(result);

        assertEquals(complaint.getComplaintId(), result.getComplaintId());
        assertEquals(complaint.getComplaintStatus(), result.getComplaintStatus());
        assertEquals(complaint.getComplaintTitle(), result.getComplaintTitle());
        assertEquals(complaint.getComplaintDescription(), result.getComplaintDescription());
        assertEquals(complaint.getResident().getResidentId(), result.getResident().getResidentId());
    }

    @Test
    void test_AddComplaint_Invalid() {
        complaint = Complaint.builder()
                .complaintId(0)
                .resident(resident)
                .complaintTitle("Broken Street Light")
                .complaintDescription("Street light near Block A is not working.")
                .complaintDate(LocalDate.now())
                .complaintStatus("Open")
                .build();

        assertThrows(RuntimeException.class, () -> complaintDAO.addComplaint(complaint));
    }

    @Test
    void test_FindById_Found() {
        when(complaintRepo.findById(1)).thenReturn(Optional.of(complaint));

        Optional<Complaint> result = complaintDAO.findById(1);

        assertTrue(result.isPresent());
        assertEquals(complaint.getComplaintId(), result.get().getComplaintId());
    }

    @Test
    void test_FindById_NotFound() {
        when(complaintRepo.findById(99)).thenReturn(Optional.empty());

        Optional<Complaint> result = complaintDAO.findById(99);

        assertFalse(result.isPresent());
    }

    @Test
    void test_UpdateComplaintStatus() {
        complaint.setComplaintStatus("resolved");
        when(complaintRepo.save(complaint)).thenReturn(complaint);

        Complaint result = complaintDAO.updateComplaintStatus(complaint);

        assertNotNull(result);
        assertEquals("resolved", result.getComplaintStatus());
    }

    @Test
    void test_ViewAllComplaints() {
        Complaint secondComplaint = Complaint.builder()
                .complaintId(2)
                .resident(resident)
                .complaintTitle("Water leakage in kitchen pipe")
                .complaintDescription("Leakage issue in Block B.")
                .complaintDate(LocalDate.now())
                .complaintStatus("in progress")
                .build();

        when(complaintRepo.findAll()).thenReturn(List.of(complaint, secondComplaint));

        List<Complaint> result = complaintDAO.viewAllComplaints();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Broken Street Light", result.get(0).getComplaintTitle());
        assertEquals("Water leakage in kitchen pipe", result.get(1).getComplaintTitle());

    }
}