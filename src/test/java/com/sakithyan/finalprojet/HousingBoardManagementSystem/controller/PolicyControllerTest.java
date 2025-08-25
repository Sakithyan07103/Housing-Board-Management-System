package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.PolicyServiceImpl;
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
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

public class PolicyControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private PolicyController policyController;

    @Mock
    private PolicyServiceImpl policyService;

    private static final String POLICY_REQUEST_BODY =
            "{\"policyId\":1," +
                    "\"policyName\":\"Clean Park\"," +
                    "\"policyDescription\":\"Proposal to keep parks clean\"," +
                    "\"policyStatus\":true," +
                    "\"policyCreatedDate\":\"2025-08-20\"," +
                    "\"policyTotalVotes\":10}";

    private static final String POLICY_RESPONSE_BODY =
            "{\"policyId\":1," +
                    "\"policyName\":\"Clean Park\"," +
                    "\"policyDescription\":\"Proposal to keep parks clean\"," +
                    "\"policyStatus\":true," +
                    "\"policyCreatedDate\":\"2025-08-20\"," +
                    "\"policyTotalVotes\":10}";

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(policyController).build();
    }

    @Test
    public void testSuggestPolicy() throws Exception {
        PolicyDTO dto = new PolicyDTO(
                1,
                "Clean Park",
                "Proposal to keep parks clean",
                true,
                LocalDate.of(2025, 8, 20),
                10
        );

        when(policyService.suggestPolicy(any())).thenReturn(dto);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/policy")
                .contentType(MediaType.APPLICATION_JSON)
                .content(POLICY_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(POLICY_RESPONSE_BODY, result.andReturn().getResponse().getContentAsString());
    }

    @Test
    public void testUpdatePolicyStatus() throws Exception {
        PolicyDTO dto = new PolicyDTO(
                1,
                "Clean Park",
                "Proposal to keep parks clean",
                false,
                LocalDate.of(2025, 8, 20),
                12
        );

        when(policyService.updatePolicyStatus(anyInt(), anyBoolean())).thenReturn(dto);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.put("/policy/1?status=false"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
    }

    @Test
    public void testViewAllPolicies() throws Exception {
        PolicyDTO dto = new PolicyDTO(
                1,
                "Clean Park",
                "Proposal to keep parks clean",
                true,
                LocalDate.of(2025, 8, 20),
                10
        );

        when(policyService.viewAllPolicies()).thenReturn(Collections.singletonList(dto));

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/policy"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
    }

    @Test
    public void testUpdatePolicyVoteCount() throws Exception {
        PolicyVoteDTO voteDto = new PolicyVoteDTO(1, 101, 55, true);

        when(policyService.updatePolicyVoteCount(anyInt())).thenReturn(voteDto);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.put("/policy/count/1"));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertTrue(result.andReturn().getResponse().getContentAsString().contains("\"policyVoteId\":1"));
        Assertions.assertTrue(result.andReturn().getResponse().getContentAsString().contains("\"policyId\":101"));
        Assertions.assertTrue(result.andReturn().getResponse().getContentAsString().contains("\"residentId\":55"));
        Assertions.assertTrue(result.andReturn().getResponse().getContentAsString().contains("\"policyVote\":true"));
    }

}
