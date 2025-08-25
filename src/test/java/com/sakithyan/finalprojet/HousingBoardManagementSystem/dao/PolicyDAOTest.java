package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.PolicyTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.PolicyRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class PolicyDAOTest {

    @Mock
    PolicyRepo policyRepo;

    @InjectMocks
    PolicyDAO policyDAO;

    Policy policy;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        policy = PolicyTestFactory.createPolicy();
    }

    @Test
    void test_SavePolicy_Success() {
        when(policyRepo.save(policy)).thenReturn(policy);

        Policy result = policyDAO.savePolicy(policy);

        assertNotNull(result);
        assertEquals(policy.getPolicyName(), result.getPolicyName());
        assertEquals(policy.getPolicyDescription(), result.getPolicyDescription());
        assertEquals(policy.getPolicyTotalVotes(), result.getPolicyTotalVotes());
        assertEquals(policy.getPolicyCreatedDate(), result.getPolicyCreatedDate());
    }

    @Test
    void test_SavePolicy_Invalid() {
        Policy invalidPolicy = Policy.builder()
                .policyId(0)
                .policyName("ab")      // <3 chars
                .policyDescription("xyz") // <5 chars
                .policyStatus(true)
                .policyCreatedDate(LocalDate.now())
                .build();

        assertThrows(RuntimeException.class, () -> policyDAO.savePolicy(invalidPolicy));
    }

    @Test
    void test_findById_Found() {
        when(policyRepo.findById(1)).thenReturn(Optional.ofNullable(policy));
        Optional<Policy> result = policyDAO.findById(1);
        assertTrue(result.isPresent());
        assertEquals(policy.getPolicyId(), result.get().getPolicyId());
    }

    @Test
    void test_findById_NotFound() {
        when(policyRepo.findById(1)).thenReturn(Optional.empty());

        Optional<Policy> result = policyDAO.findById(1);
        assertFalse(result.isPresent());
    }

    @Test
    void test_FindAllPolicies() {
        policy = PolicyTestFactory.createPolicy();
        when(policyRepo.findAll()).thenReturn(List.of(policy));

        List<Policy> result = policyDAO.findAllPolicies();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void test_FindActivePolicies() {
        Policy policy = PolicyTestFactory.createPolicy();
        when(policyRepo.findByPolicyStatusTrue()).thenReturn(List.of(policy));

        List<Policy> result = policyDAO.findActivePolicies();

        assertNotNull(result, "The result list should not be null");
        assertEquals(1, result.size(), "There should be at least one active policy");
        assertEquals(policy.getPolicyId(), result.getFirst().getPolicyId(), "Policy ID should match");
        assertTrue(result.getFirst().isPolicyStatus(), "The policy status should be active");
    }
}