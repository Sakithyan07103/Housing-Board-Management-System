package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ComplaintDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ComplaintServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

public class ComplaintControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private ComplaintController complaintController;

    @Mock
    private ComplaintServiceImpl complaintService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private ComplaintDTO sampleComplaint;

    private static String COMPLAINT_REQUEST_BODY =
            "{\"complaintId\":1,\"residentId\":101,\"complaintTitle\":\"Broken Street Light\"," +
                    "\"complaintDescription\":\"The street light near Block A is not working.\"," +
                    "\"complaintDate\":\"2025-08-20\",\"complaintStatus\":\"OPEN\"}";

    private static String COMPLAINT_RESPONSE_BODY = COMPLAINT_REQUEST_BODY;


    @BeforeEach
    public void setup() throws Exception {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(complaintController).build();

        sampleComplaint = new ComplaintDTO(
                1,
                101,
                "Broken Street Light",
                "The street light near Block A is not working.",
                LocalDate.of(2025, 8, 20),
                "OPEN"
        );

        COMPLAINT_REQUEST_BODY = objectMapper.writeValueAsString(sampleComplaint);
        COMPLAINT_RESPONSE_BODY = objectMapper.writeValueAsString(sampleComplaint);
    }

    @Test
    public void testAddComplaint() throws Exception {
        when(complaintService.addComplaint(any())).thenReturn(sampleComplaint);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/complaints")
                .contentType(MediaType.APPLICATION_JSON)
                .content(COMPLAINT_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(COMPLAINT_RESPONSE_BODY, result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testGetAllComplaints() throws Exception {
        List<ComplaintDTO> complaints = Arrays.asList(sampleComplaint);
        when(complaintService.viewAllComplaints()).thenReturn(complaints);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/complaints"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(objectMapper.writeValueAsString(complaints),
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testUpdateComplaintStatus() throws Exception {
        ComplaintDTO updatedComplaint = new ComplaintDTO(
                1,
                101,
                "Broken Street Light",
                "The street light near Block A is not working.",
                LocalDate.of(2025, 8, 20),
                "RESOLVED"
        );

        when(complaintService.updateComplaintStatus(anyInt(), anyString())).thenReturn(updatedComplaint);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.put("/complaints/1/RESOLVED"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(objectMapper.writeValueAsString(updatedComplaint),
                result.andReturn().getResponse().getContentAsString());
    }
}
