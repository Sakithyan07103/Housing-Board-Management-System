package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.VisitorDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.VisitorServiceImpl;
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

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class VisitorControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private VisitorController visitorController;

    @Mock
    private VisitorServiceImpl visitorService;

    private static String VISITOR_REQUEST_BODY;
    private static String VISITOR_RESPONSE_BODY;
    private static String VISITOR_LIST_RESPONSE_BODY;

    @BeforeEach
    public void setup() throws Exception {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(visitorController).build();

        VisitorDTO sampleVisitor = new VisitorDTO(
                1,
                "Alex",
                LocalDateTime.of(2025, 8, 20, 10, 0),
                LocalDateTime.of(2025, 8, 20, 12, 0),
                101
        );

        VISITOR_REQUEST_BODY = "{"
                + "\"visitorId\":1,"
                + "\"visitorName\":\"Alex\","
                + "\"inTime\":\"2025-08-20T10:00:00\","
                + "\"outTime\":\"2025-08-20T12:00:00\","
                + "\"residentId\":101"
                + "}";

        VISITOR_RESPONSE_BODY = VISITOR_REQUEST_BODY;
        VISITOR_LIST_RESPONSE_BODY = "[" + VISITOR_REQUEST_BODY + "]";
    }

    @Test
    public void testInsertVisitor() throws Exception {
        when(visitorService.insertVisitor(any())).thenReturn(
                new VisitorDTO(1, "Alex",
                        LocalDateTime.of(2025, 8, 20, 10, 0),
                        LocalDateTime.of(2025, 8, 20, 12, 0),
                        101)
        );

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/visitor")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VISITOR_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(VISITOR_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testGetVisitorsByResident() throws Exception {
        when(visitorService.getVisitorsByResident()).thenReturn(
                Arrays.asList(new VisitorDTO(1, "Alex",
                        LocalDateTime.of(2025, 8, 20, 10, 0),
                        LocalDateTime.of(2025, 8, 20, 12, 0),
                        101))
        );

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/visitor"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(VISITOR_LIST_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testGetVisitorsByDate() throws Exception {
        when(visitorService.getVisitorsByDate(any())).thenReturn(
                Arrays.asList(new VisitorDTO(1, "Alex",
                        LocalDateTime.of(2025, 8, 20, 10, 0),
                        LocalDateTime.of(2025, 8, 20, 12, 0),
                        101))
        );

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/visitor/2025-08-20"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(VISITOR_LIST_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }
}



