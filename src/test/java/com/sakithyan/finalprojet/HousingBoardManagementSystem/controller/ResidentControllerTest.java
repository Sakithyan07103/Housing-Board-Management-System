package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ResidentDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ResidentServiceImpl;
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
import static org.mockito.Mockito.when;

public class ResidentControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private ResidentController residentController;

    @Mock
    private ResidentServiceImpl residentService;

    private ObjectMapper objectMapper = new ObjectMapper();

    private ResidentDTO sampleResident;

    private static String RESIDENT_REQUEST_BODY =
            "{\"residentId\":1,\"residentName\":\"John Doe\",\"residentEmail\":\"john@mail.com\"}";
    private static String RESIDENT_RESPONSE_BODY =
            "{\"residentId\":1,\"residentName\":\"John Doe\",\"residentEmail\":\"john@mail.com\"}";


    @BeforeEach
    public void setup() throws Exception {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(residentController).build();

        sampleResident = new ResidentDTO(
                1, "John Doe", "pass123",
                "john@mail.com", "9876543210", "male",
                LocalDate.of(1995, 5, 10), 101,
                LocalDate.of(2020, 1, 1), true
        );

        RESIDENT_REQUEST_BODY = objectMapper.writeValueAsString(sampleResident);
        RESIDENT_RESPONSE_BODY = objectMapper.writeValueAsString(sampleResident);
    }

    @Test
    public void testCreateResident() throws Exception {
        when(residentService.createResident(any())).thenReturn(sampleResident);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/resident")
                .contentType(MediaType.APPLICATION_JSON)
                .content(RESIDENT_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(RESIDENT_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testFindAllResidents() throws Exception {
        List<ResidentDTO> residents = Arrays.asList(sampleResident);
        when(residentService.findAllResidents()).thenReturn(residents);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/resident"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(objectMapper.writeValueAsString(residents),
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testUpdateResidentDetails() throws Exception {
        when(residentService.updateResidentDetails(any())).thenReturn(sampleResident);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.put("/resident")
                .contentType(MediaType.APPLICATION_JSON)
                .content(RESIDENT_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(RESIDENT_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testRemoveResidentById() throws Exception {
        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.delete("/resident"));
        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
    }

    @Test
    public void testUpdateFlatResident() throws Exception {
        when(residentService.updateFlatResident(anyInt())).thenReturn(sampleResident);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.put("/resident/102"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
    }
}

