package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyVoteTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.PolicyVoteRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PolicyVoteDAOTest {

    @Mock
    private PolicyVoteRepo policyVoteRepo;

    @InjectMocks
    private PolicyVoteDAO policyVoteDAO;

    private Policy policy;
    private Resident resident;
    private PolicyVote vote;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        policy = PolicyTestFactory.createPolicy();
        resident = ResidentTestFactory.createResident();
        vote = PolicyVoteTestFactory.createPolicyVote(policy, resident);
    }

    @Test
    void test_SaveVote() {
        when(policyVoteRepo.save(vote)).thenReturn(vote);

        PolicyVote result = policyVoteDAO.saveVote(vote);

        assertNotNull(result);
        assertEquals(vote.getPolicyVoteId(), result.getPolicyVoteId());
        verify(policyVoteRepo, times(1)).save(vote);
    }

    @Test
    void test_FindById() {
        when(policyVoteRepo.findById(1)).thenReturn(Optional.of(vote));

        Optional<PolicyVote> result = policyVoteDAO.findById(1);

        assertTrue(result.isPresent());
        assertEquals(vote.getPolicyVoteId(), result.get().getPolicyVoteId());
        verify(policyVoteRepo, times(1)).findById(1);
    }

    @Test
    void test_HasResidentVoted() {
        when(policyVoteRepo.existsByPolicyPolicyIdAndResidentResidentId(policy.getPolicyId(),
                resident.getResidentId()))
                .thenReturn(true);

        boolean result = policyVoteDAO.hasResidentVoted(policy.getPolicyId(), resident.getResidentId());

        assertTrue(result);
        verify(policyVoteRepo, times(1))
                .existsByPolicyPolicyIdAndResidentResidentId(policy.getPolicyId(), resident.getResidentId());
    }

    @Test
    void test_GetVotesByPolicy() {
        when(policyVoteRepo.findByPolicyPolicyId(policy.getPolicyId())).thenReturn(List.of(vote));

        List<PolicyVote> result = policyVoteDAO.getVotesByPolicy(policy.getPolicyId());

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(vote.getPolicyVoteId(), result.get(0).getPolicyVoteId());
        verify(policyVoteRepo, times(1)).findByPolicyPolicyId(policy.getPolicyId());
    }

    @Test
    void test_CountYesVotes() {
        when(policyVoteRepo.countByPolicyPolicyIdAndPolicyVoteTrue(policy.getPolicyId())).thenReturn(5L);

        long result = policyVoteDAO.countYesVotes(policy.getPolicyId());

        assertEquals(5L, result);
        verify(policyVoteRepo, times(1)).countByPolicyPolicyIdAndPolicyVoteTrue
                (policy.getPolicyId());
    }

    @Test
    void test_CountNoVotes() {
        when(policyVoteRepo.countByPolicyPolicyIdAndPolicyVoteFalse(policy.getPolicyId())).thenReturn(3L);

        long result = policyVoteDAO.countNoVotes(policy.getPolicyId());

        assertEquals(3L, result);
        verify(policyVoteRepo, times(1)).countByPolicyPolicyIdAndPolicyVoteFalse
                (policy.getPolicyId());
    }
}
