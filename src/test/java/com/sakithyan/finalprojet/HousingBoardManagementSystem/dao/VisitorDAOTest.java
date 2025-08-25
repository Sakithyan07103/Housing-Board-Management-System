package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.VisitorTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.visitorexceptions.InvalidVisitorDetail;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.VisitorRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class VisitorDAOTest {

    @Mock
    VisitorRepo visitorRepo;

    @InjectMocks
    VisitorDAO visitorDAO;

    Visitor visitor;

    Resident resident;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        resident = new Resident();
        resident.setResidentId(1);
        resident.setResidentName("Alic visitor");
        visitor = VisitorTestFactory.createVisitor(resident);
    }

    @Test
    void test_InsertVisitor_Success() {
        when(visitorRepo.save(visitor)).thenReturn(visitor);

        Visitor result = visitorDAO.insertVisitor(visitor);

        assertNotNull(result);
        assertEquals(visitor.getVisitorName(), result.getVisitorName());
        assertEquals(visitor.getVisitorEntryTime(), result.getVisitorEntryTime());
        assertEquals(visitor.getVisitorExitTime(), result.getVisitorExitTime());
        assertEquals(visitor.getResident().getResidentId(), result.getResident().getResidentId());
    }

    @Test
    void test_InsertVisitor_Invalid() {
        Visitor invalidVisitor = Visitor.builder()
                .visitorId(1)
                .visitorName("sakii")
                .visitorEntryTime(null)
                .visitorExitTime(null)
                .resident(resident)
                .build();

        assertThrows(InvalidVisitorDetail.class, () -> visitorDAO.insertVisitor(invalidVisitor));
    }

    @Test
    void test_GetVisitorsByResident_Found() {
        visitor = VisitorTestFactory.createVisitor(resident);
        when(visitorRepo.findByResidentResidentId(resident.getResidentId())).thenReturn(List.of(visitor));

        List<Visitor> result = visitorDAO.getVisitorsByResident(resident.getResidentId());

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(visitor.getVisitorId(), result.getFirst().getVisitorId());
    }

    @Test
    void test_GetVisitorsByResident_NotFound() {
        when(visitorRepo.findByResidentResidentId(resident.getResidentId())).thenReturn(Collections.emptyList());
        List<Visitor> result = visitorDAO.getVisitorsByResident(resident.getResidentId());
        assertTrue(result.isEmpty());
    }

    @Test
    void test_getVisitorsByDate_Found() {
         visitor = VisitorTestFactory.createVisitor(resident);

         when(visitorRepo.findByDate(resident.getMoveInDate())).thenReturn(List.of(visitor));

         List<Visitor> result = visitorDAO.getVisitorsByDate(resident.getMoveInDate());

         assertNotNull(result);
         assertEquals(1, result.size());
         assertEquals(visitor.getVisitorEntryTime(), result.getFirst().getVisitorEntryTime());
    }

    @Test
    void test_getVisitorsByDate_NotFound() {
        when(visitorRepo.findByDate(resident.getMoveInDate())).thenReturn(Collections.emptyList());
        List<Visitor> result = visitorDAO.getVisitorsByDate(resident.getMoveInDate());

        assertTrue(result.isEmpty());
    }
}