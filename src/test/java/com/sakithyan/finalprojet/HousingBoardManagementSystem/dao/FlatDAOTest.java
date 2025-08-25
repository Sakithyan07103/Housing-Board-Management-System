package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.FlatTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.flatexceptions.FlatDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.FlatRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class FlatDAOTest {

    @Mock
    FlatRepo flatRepo;

    @InjectMocks
    FlatDAO flatDAO;

    Flat flat;

    Resident resident;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        resident = new Resident();
        resident.setResidentId(1);
        resident.setResidentName("sakii");
        flat = FlatTestFactory.createFlat(resident);
    }

    @Test
    void test_CreateFlat_Success() {
        when(flatRepo.save(flat)).thenReturn(flat);

        Flat result = flatDAO.createFlat(flat);

        assertNotNull(result);
        assertEquals(flat.getFlatBlock(), result.getFlatBlock());
        assertEquals(flat.getFlatBedroom(), result.getFlatBedroom());
        assertEquals(flat.getFlatFloor(), result.getFlatFloor());
        assertEquals(flat.getResident().getResidentId(), result.getResident().getResidentId());
    }

    @Test
    void test_CreateFlat_Invalid() {
        Flat invalidFlat = Flat.builder()
                .flatNum(0)
                .flatBlock("gg")
                .flatBedroom(10)
                .flatFloor(200)
                .build();
        assertThrows(FlatDoesNotExist.class, () -> flatDAO.createFlat(invalidFlat));
    }

    @Test
    void test_FindFlatNByNum_Found() {
        when(flatRepo.findByFlatNum(2)).thenReturn(flat);

        Optional<Flat> result = Optional.ofNullable(flatDAO.findFlatByNum(2));
        assertTrue(result.isPresent());
        assertEquals(flat.getFlatNum(), result.get().getFlatNum());
    }

    @Test
    void test_FindFlatNByNum_NotFound() {
        when(flatRepo.findByFlatNum(2)).thenReturn(null);

        Optional<Flat> result = Optional.ofNullable(flatDAO.findFlatByNum(2));

        assertFalse(result.isPresent());
    }

    @Test
    void test_ExistFlatNum() {
        when(flatRepo.existsByFlatNum(1)).thenReturn(true);

        boolean exist = flatDAO.existFlatNum(1);
        assertTrue(exist);
    }

    @Test
    void test_FindByOccupiedTrue() {
        List<Flat> occupiedFlats = List.of(flat);
        when(flatRepo.findByResidentOccupiedTrue()).thenReturn(occupiedFlats);

        List<Flat> result = flatDAO.findByOccupiedTrue();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(flat.getFlatNum(), result.getFirst().getFlatNum());
    }

    @Test
    void test_FindFlatByResidentId_Found() {
        when(flatRepo.findByResident_ResidentId(1)).thenReturn(Optional.of(flat));
        Optional<Flat> result = Optional.ofNullable(flatDAO.findFlatByResidentId(1));

        assertNotNull(result);
        assertEquals(101, result.get().getFlatNum());
    }

    @Test
    void test_FindFlatByResidentId_NotFound() {
        when(flatRepo.findByResident_ResidentId(1)).thenReturn(Optional.empty());

        Optional<Flat> result = Optional.ofNullable(flatDAO.findFlatByResidentId(1));
        assertFalse(result.isPresent());
    }
}