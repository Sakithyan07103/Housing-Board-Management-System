package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.FlatDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.FlatServiceImpl;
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

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class FlatControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private FlatController flatController;

    @Mock
    private FlatServiceImpl flatService;

    private FlatDTO sampleFlat;

    private ObjectMapper objectMapper = new ObjectMapper();


    private static  String FLAT_REQUEST_BODY =
            "{\"flatNumber\":101,\"block\":\"A\",\"floor\":2,\"rooms\":3,\"occupied\":true,\"residentId\":1}";

    private static  String FLAT_RESPONSE_BODY =
            "{\"data\":{\"isSuccess\":true}}";

    @BeforeEach
    public void setup() throws Exception {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(flatController).build();
        sampleFlat = new FlatDTO(101, "A", 2, 3,
                true, 1);

        // Serialize once for reuse in tests
        FLAT_REQUEST_BODY = objectMapper.writeValueAsString(sampleFlat);
        FLAT_RESPONSE_BODY = objectMapper.writeValueAsString(sampleFlat);
    }

    @Test
    public void testCreateFlat() throws Exception {
        when(flatService.createFlat(any())).thenReturn(sampleFlat);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/flat")
                .contentType(MediaType.APPLICATION_JSON)
                .content(FLAT_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(FLAT_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testGetAllOccupiedFlats() throws Exception {
        List<FlatDTO> flats = Arrays.asList(sampleFlat);
        when(flatService.getAllOccupiedFlats()).thenReturn(flats);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/flat"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(objectMapper.writeValueAsString(flats),
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testUpdateFlat() throws Exception {
        when(flatService.updateFlat(any())).thenReturn(sampleFlat);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.put("/flat")
                .contentType(MediaType.APPLICATION_JSON)
                .content(FLAT_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(FLAT_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }
}
