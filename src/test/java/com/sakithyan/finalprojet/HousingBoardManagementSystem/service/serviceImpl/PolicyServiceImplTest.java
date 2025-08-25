package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyVoteDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyVoteTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.PolicyMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.PolicyVoteMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;



class PolicyServiceImplTest {

    @InjectMocks
    private PolicyServiceImpl policyService;

    @Mock
    private PolicyDAO policyDAO;

    @Mock
    private PolicyVoteDAO policyVoteDAO;

    @Mock
    private PolicyMapper policyMapper;

    @Mock
    private PolicyVoteMapper policyVoteMapper;

    private Policy policy;
    private PolicyDTO policyDTO;
    private Resident resident;
    private PolicyVote policyVote;
    private PolicyVoteDTO policyVoteDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        policy = PolicyTestFactory.createPolicy();
        resident = ResidentTestFactory.createResident();
        policyVote = PolicyVoteTestFactory.createPolicyVote(policy, resident);

        policyDTO = new PolicyDTO(
                policy.getPolicyId(),
                policy.getPolicyName(),
                policy.getPolicyDescription(),
                policy.isPolicyStatus(),
                policy.getPolicyCreatedDate(),
                policy.getPolicyTotalVotes()
        );

        policyVoteDTO = new PolicyVoteDTO();
        policyVoteDTO.setPolicyVoteId(policyVote.getPolicyVoteId());
        policyVoteDTO.setPolicyId(policy.getPolicyId());
        policyVoteDTO.setResidentId(resident.getResidentId());
    }

    @Test
    void testSuggestPolicy_Success() {
        when(policyMapper.PolicyDTOToPolicy(policyDTO)).thenReturn(policy);
        when(policyDAO.savePolicy(any(Policy.class))).thenReturn(policy);
        when(policyMapper.PolicyToPolicyDTO(policy)).thenReturn(policyDTO);

        PolicyDTO result = policyService.suggestPolicy(policyDTO);

        assertNotNull(result);
        assertEquals(policyDTO.getPolicyName(), result.getPolicyName());
        verify(policyDAO, times(1)).savePolicy(policy);
    }

    @Test
    void testUpdatePolicyStatus_Success() {
        when(policyDAO.findById(policy.getPolicyId())).thenReturn(Optional.of(policy));
        when(policyDAO.savePolicy(policy)).thenReturn(policy);
        when(policyMapper.PolicyToPolicyDTO(policy)).thenReturn(policyDTO);

        PolicyDTO result = policyService.updatePolicyStatus(policy.getPolicyId(), false);

        assertNotNull(result);
        assertFalse(policy.isPolicyStatus());
        verify(policyDAO, times(1)).savePolicy(policy);
    }

    @Test
    void testUpdatePolicyStatus_PolicyNotFound() {
        when(policyDAO.findById(policy.getPolicyId())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> policyService.updatePolicyStatus(policy.getPolicyId(), false));
    }

    @Test
    void testUpdatePolicyVoteCount_Success() {
        when(policyVoteDAO.findById(policyVote.getPolicyVoteId())).thenReturn(Optional.of(policyVote));
        when(policyVoteDAO.countYesVotes(policy.getPolicyId())).thenReturn(5L);
        when(policyVoteDAO.countNoVotes(policy.getPolicyId())).thenReturn(3L);
        when(policyDAO.savePolicy(policy)).thenReturn(policy);
        when(policyVoteMapper.policyVoteTopolicyVoteDTO(policyVote)).thenReturn(policyVoteDTO);

        PolicyVoteDTO result = policyService.updatePolicyVoteCount(policyVote.getPolicyVoteId());

        assertNotNull(result);
        assertEquals(8, policy.getPolicyTotalVotes()); // 5 yes + 3 no
        verify(policyDAO, times(1)).savePolicy(policy);
    }

    @Test
    void testUpdatePolicyVoteCount_VoteNotFound() {
        when(policyVoteDAO.findById(1)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> policyService.updatePolicyVoteCount(1));
    }

    @Test
    void testViewAllPolicies() {
        when(policyDAO.findAllPolicies()).thenReturn(List.of(policy));
        when(policyMapper.PolicyListToPolicyDtoList(List.of(policy))).thenReturn(List.of(policyDTO));

        List<PolicyDTO> result = policyService.viewAllPolicies();

        assertEquals(1, result.size());
        assertEquals(policy.getPolicyName(), result.get(0).getPolicyName());
    }

    @Test
    void testViewActivePolicies() {
        when(policyDAO.findActivePolicies()).thenReturn(List.of(policy));
        when(policyMapper.PolicyListToPolicyDtoList(List.of(policy))).thenReturn(List.of(policyDTO));

        List<PolicyDTO> result = policyService.viewActivePolicies();

        assertEquals(1, result.size());
        assertTrue(result.get(0).isPolicyStatus());
    }
}


