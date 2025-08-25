package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.PolicyVoteDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyVoteTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.PolicyVoteMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PolicyVoteServiceImplTest {

    @InjectMocks
    private PolicyVoteServiceImpl policyVoteService;

    @Mock
    private PolicyVoteDAO policyVoteDAO;

    @Mock
    private PolicyDAO policyDAO;

    @Mock
    private ResidentDAO residentDAO;

    @Mock
    private PolicyVoteMapper policyVoteMapper;

    @Mock
    private Authentication authentication;

    @Mock
    private SecurityContext securityContext;

    private Resident resident;
    private Policy policy;
    private PolicyVote policyVote;
    private PolicyVoteDTO policyVoteDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        SecurityContextHolder.setContext(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("john_doe");

        resident = ResidentTestFactory.createResident();
        policy = PolicyTestFactory.createPolicy();
        policyVote = PolicyVoteTestFactory.createPolicyVote(policy, resident);

        policyVoteDTO = new PolicyVoteDTO();
        policyVoteDTO.setPolicyId(policy.getPolicyId());
        policyVoteDTO.setPolicyVote(true);
        policyVoteDTO.setResidentId(resident.getResidentId());

        when(residentDAO.findByResidentName("john_doe")).thenReturn(resident);
    }

    @Test
    void testVoteForPolicy_Success() {
        when(policyVoteDAO.hasResidentVoted(policyVoteDTO.getPolicyId(), resident.getResidentId())).
                thenReturn(false);
        when(policyDAO.findById(policyVoteDTO.getPolicyId())).thenReturn(Optional.of(policy));
        when(policyVoteDAO.saveVote(any(PolicyVote.class))).thenReturn(policyVote);
        when(policyVoteMapper.policyVoteTopolicyVoteDTO(policyVote)).thenReturn(policyVoteDTO);
        when(policyDAO.savePolicy(policy)).thenReturn(policy);

        PolicyVoteDTO result = policyVoteService.voteForPolicy(policyVoteDTO);

        assertNotNull(result);
        assertEquals(policyVoteDTO.getPolicyId(), result.getPolicyId());
        assertEquals(policyVoteDTO.isPolicyVote(), result.isPolicyVote());
        verify(policyDAO, times(1)).savePolicy(policy);
    }

    @Test
    void testVoteForPolicy_AlreadyVoted() {
        when(policyVoteDAO.hasResidentVoted(policyVoteDTO.getPolicyId(), resident.getResidentId())).
                thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> policyVoteService.voteForPolicy(policyVoteDTO));

        assertEquals("Resident has already voted for this policy.", exception.getMessage());
    }

    @Test
    void testVoteForPolicy_PolicyNotFound() {
        when(policyVoteDAO.hasResidentVoted(policyVoteDTO.getPolicyId(), resident.getResidentId())).
                thenReturn(false);
        when(policyDAO.findById(policyVoteDTO.getPolicyId())).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> policyVoteService.voteForPolicy(policyVoteDTO));

        assertEquals("No policy exists", exception.getMessage());
    }

    @Test
    void testGetPolicyVotingReport() {
        when(policyVoteDAO.countYesVotes(policy.getPolicyId())).thenReturn(5L);
        when(policyVoteDAO.countNoVotes(policy.getPolicyId())).thenReturn(3L);

        Map<String, Object> report = policyVoteService.getPolicyVotingReport(policy.getPolicyId());

        assertEquals(5L, report.get("yesVotes"));
        assertEquals(3L, report.get("noVotes"));
        assertEquals(8L, report.get("totalVotes"));
        assertEquals(policy.getPolicyId(), report.get("policyId"));
    }
}
