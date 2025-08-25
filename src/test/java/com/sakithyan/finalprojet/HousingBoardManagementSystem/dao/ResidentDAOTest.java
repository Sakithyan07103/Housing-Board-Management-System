package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.InvalidResidentException;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ResidentRepo;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

class ResidentDAOTest {

    @Mock
    private ResidentRepo residentRepo;

    @InjectMocks
    private ResidentDAO residentDAO;

    private Resident resident;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        resident = ResidentTestFactory.createResident();
    }

    @Test
    void test_CreateResident_Success() {
        when(residentRepo.save(resident)).thenReturn(resident);

        Resident result = residentDAO.createResident(resident);

        assertNotNull(result);
        assertEquals(resident.getResidentName(), result.getResidentName());
        assertEquals(resident.getResidentPassword(), result.getResidentPassword());
        assertEquals(resident.getResidentMail(), result.getResidentMail());
        assertEquals(resident.getResidentPhoneNumber(), result.getResidentPhoneNumber());
    }

    @Test
    void test_CreateResident_Invalid() {
        Resident invalidResident = Resident.builder()
                .residentName("JD")
                .residentMail("invalidMail")
                .build();

        assertThrows(InvalidResidentException.class, () -> residentDAO.createResident(invalidResident));
    }

    @Test
    void test_FindResidentById_Found() {
        when(residentRepo.findById(1)).thenReturn(Optional.of(resident));

        Optional<Resident> result = residentDAO.findResidentById(1);

        assertTrue(result.isPresent());
        assertEquals("John Doe", result.get().getResidentName());
    }

    @Test
    void test_FindResidentById_NotFound() {
        when(residentRepo.findById(2)).thenReturn(Optional.empty());

        Optional<Resident> result = residentDAO.findResidentById(2);

        assertFalse(result.isPresent());
    }

    @Test
    void test_ExistResidentById() {
        when(residentRepo.existsById(1)).thenReturn(true);

        boolean exists = residentDAO.exitResidentById(1);

        assertTrue(exists);
    }

    @Test
    void test_FindAllResidents() {
        when(residentRepo.findAll()).thenReturn(List.of(resident));

        List<Resident> result = residentDAO.findAllResidents();

        assertEquals(1, result.size());
        assertEquals("John Doe", result.get(0).getResidentName());
    }

    @Test
    void test_DeleteResidentById() {
        doNothing().when(residentRepo).deleteById(1);

        residentDAO.deleteResidentById(1);

    }

    @Test
    void test_CheckResidentExist() {
        when(residentRepo.existsById(1)).thenReturn(true);

        boolean exists = residentDAO.checkResidentExist(1);

        assertTrue(exists);
    }

    @Test
    void test_FindByResidentName() {
        when(residentRepo.findByResidentName("John Doe")).thenReturn(resident);

        Resident result = residentDAO.findByResidentName("John Doe");

        assertNotNull(result);
        assertEquals("John Doe", result.getResidentName());
    }
}
