package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ComplaintDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ComplaintTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ComplaintDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.complaintexceptions.InvalidComplaintDetails;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ComplaintMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ComplaintServiceImplTest {

    @InjectMocks
    private ComplaintServiceImpl complaintService;

    @Mock
    private ComplaintDAO complaintDAO;

    @Mock
    private ResidentDAO residentDAO;

    @Mock
    private ComplaintMapper complaintMapper;

    @Mock
    private Authentication authentication;

    @Mock
    private SecurityContext securityContext;

    private Resident resident;
    private Complaint complaint;
    private ComplaintDTO complaintDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        SecurityContextHolder.setContext(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("john_doe");

        resident = ResidentTestFactory.createResident();
        complaint = ComplaintTestFactory.createComplaint(resident);

        complaintDTO = new ComplaintDTO();
        complaintDTO.setComplaintId(1);
        complaintDTO.setResidentId(resident.getResidentId());
        complaintDTO.setComplaintTitle(complaint.getComplaintTitle());
        complaintDTO.setComplaintDescription(complaint.getComplaintDescription());
        complaintDTO.setComplaintDate(LocalDate.now());
        complaintDTO.setComplaintStatus("Open");

        when(residentDAO.findByResidentName("john_doe")).thenReturn(resident);
    }

    @Test
    void testAddComplaint_Success() {
        when(complaintDAO.addComplaint(any(Complaint.class))).thenReturn(complaint);
        when(complaintMapper.complaintToComplaintDTO(complaint)).thenReturn(complaintDTO);

        ComplaintDTO result = complaintService.addComplaint(complaintDTO);

        assertNotNull(result);
        assertEquals("Broken Street Light", result.getComplaintTitle());
        verify(complaintDAO, times(1)).addComplaint(any(Complaint.class));
    }

    @Test
    void testAddComplaint_InvalidDetails() {
        complaintDTO.setComplaintTitle("Short"); // less than 10 characters
        when(residentDAO.findByResidentName("john_doe")).thenReturn(resident);
        when(complaintDAO.addComplaint(any(Complaint.class))).thenThrow(new InvalidComplaintDetails());

        assertThrows(InvalidComplaintDetails.class,
                () -> complaintService.addComplaint(complaintDTO));
    }

    @Test
    void testUpdateComplaintStatus_Success() {
        when(complaintDAO.findById(1)).thenReturn(Optional.of(complaint));
        complaint.setComplaintStatus("Resolved");
        when(complaintDAO.updateComplaintStatus(complaint)).thenReturn(complaint);
        when(complaintMapper.complaintToComplaintDTO(complaint)).thenReturn(complaintDTO);

        ComplaintDTO result = complaintService.updateComplaintStatus(1, "Resolved");

        assertNotNull(result);
        assertEquals("Open", result.getComplaintStatus());
        verify(complaintDAO, times(1)).updateComplaintStatus(complaint);
    }

    @Test
    void testUpdateComplaintStatus_ComplaintNotFound() {
        when(complaintDAO.findById(1)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> complaintService.updateComplaintStatus(1, "Resolved"));

        assertEquals("Complaint not found", exception.getMessage());
    }

    @Test
    void testViewAllComplaints() {
        when(complaintDAO.viewAllComplaints()).thenReturn(List.of(complaint));
        when(complaintMapper.complaintToComplaintDTO(complaint)).thenReturn(complaintDTO);

        List<ComplaintDTO> result = complaintService.viewAllComplaints();

        assertEquals(1, result.size());
        assertEquals(complaintDTO.getComplaintTitle(), result.get(0).getComplaintTitle());
    }
}
