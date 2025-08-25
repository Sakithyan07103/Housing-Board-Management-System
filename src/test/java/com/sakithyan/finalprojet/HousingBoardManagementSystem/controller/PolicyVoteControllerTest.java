package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.PolicyVoteServiceImpl;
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

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

public class PolicyVoteControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private PolicyVoteController policyVoteController;

    @Mock
    private PolicyVoteServiceImpl policyVoteService;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static final String VOTE_REQUEST_BODY =
            "{\"policyVoteId\":1,\"policyId\":101,\"residentId\":55,\"policyVote\":true}";

    private static final String VOTE_RESPONSE_BODY =
            "{\"policyVoteId\":1,\"policyId\":101,\"residentId\":55,\"policyVote\":true}";

    private static final String REPORT_RESPONSE_BODY =
            "{\"policyId\":101,\"totalVotes\":20,\"yesVotes\":15,\"noVotes\":5}";

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(policyVoteController).build();
    }

    @Test
    public void testVoteForPolicy() throws Exception {
        PolicyVoteDTO responseDto = new PolicyVoteDTO(1, 101, 55, true);

        when(policyVoteService.voteForPolicy(any(PolicyVoteDTO.class))).thenReturn(responseDto);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/policy-votes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VOTE_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(VOTE_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testGetPolicyVotingReport() throws Exception {
        Map<String, Object> report = new HashMap<>();
        report.put("policyId", 101);
        report.put("totalVotes", 20);
        report.put("yesVotes", 15);
        report.put("noVotes", 5);

        when(policyVoteService.getPolicyVotingReport(anyInt())).thenReturn(report);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/policy-votes/101")
                .contentType(MediaType.APPLICATION_JSON));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(REPORT_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }
}
