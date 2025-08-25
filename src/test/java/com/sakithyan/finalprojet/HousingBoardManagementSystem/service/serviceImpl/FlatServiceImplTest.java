package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.FlatDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.FlatTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.FlatDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.flatexceptions.FlatDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.FlatMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class FlatServiceImplTest {

    @Mock
    private FlatDAO flatDAO;

    @Mock
    private ResidentDAO residentDAO;

    @Mock
    private FlatMapper flatMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private Authentication authentication;

    @Mock
    private SecurityContext securityContext;

    @InjectMocks
    private FlatServiceImpl flatService;

    private FlatDTO flatDTO;
    private Flat flat;
    private Resident resident;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        SecurityContextHolder.setContext(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("testResident");

        resident = new Resident();
        resident.setResidentId(1);
        resident.setResidentName("testResident");

        flat = FlatTestFactory.createFlat(resident);

        flatDTO = new FlatDTO(flat.getFlatNum(), flat.getFlatBlock(), flat.getFlatFloor(),
                flat.getFlatBedroom(), flat.isResidentOccupied(), resident.getResidentId());
    }

    @Test
    void testCreateFlat_Success() {
        when(residentDAO.findByResidentName("testResident")).thenReturn(resident);
        when(flatMapper.flatDTOToFlat(flatDTO)).thenReturn(flat);
        when(flatDAO.createFlat(any(Flat.class))).thenReturn(flat);
        when(flatMapper.flatToFlatDto(flat)).thenReturn(flatDTO);

        FlatDTO result = flatService.createFlat(flatDTO);

        assertNotNull(result);
        assertEquals(flatDTO.getFlatNum(), result.getFlatNum());
        verify(flatDAO, times(1)).createFlat(any(Flat.class));
    }

    @Test
    void testUpdateFlat_Success() {
        when(flatDAO.findFlatByNum(flatDTO.getFlatNum())).thenReturn(flat);
        when(residentDAO.findByResidentName("testResident")).thenReturn(resident);
        when(flatDAO.createFlat(any(Flat.class))).thenReturn(flat);
        when(flatMapper.flatToFlatDto(flat)).thenReturn(flatDTO);

        FlatDTO result = flatService.updateFlat(flatDTO);

        assertNotNull(result);
        assertEquals(flatDTO.getFlatNum(), result.getFlatNum());
        verify(flatDAO, times(1)).createFlat(flat);
    }

    @Test
    void testUpdateFlat_FlatDoesNotExist() {
        when(flatDAO.findFlatByNum(flatDTO.getFlatNum())).thenReturn(null);

        assertThrows(FlatDoesNotExist.class, () -> flatService.updateFlat(flatDTO));
    }

    @Test
    void testUpdateFlat_ResidentDoesNotExist() {
        when(flatDAO.findFlatByNum(flatDTO.getFlatNum())).thenReturn(flat);
        when(residentDAO.findByResidentName("testResident")).thenReturn(null);

        assertThrows(ResidentDoesNotExist.class, () -> flatService.updateFlat(flatDTO));
    }

    @Test
    void testUpdateFlat_NotAuthorizedResident() {
        Resident anotherResident = new Resident();
        anotherResident.setResidentId(2);
        anotherResident.setResidentName("anotherResident");

        when(flatDAO.findFlatByNum(flatDTO.getFlatNum())).thenReturn(flat);
        when(residentDAO.findByResidentName("testResident")).thenReturn(anotherResident);

        assertThrows(SecurityException.class, () -> flatService.updateFlat(flatDTO));
    }

    @Test
    void testGetAllOccupiedFlats() {
        when(flatDAO.findByOccupiedTrue()).thenReturn(List.of(flat));
        when(flatMapper.flatToFlatDto(flat)).thenReturn(flatDTO);

        List<FlatDTO> result = flatService.getAllOccupiedFlats();

        assertEquals(1, result.size());
        assertEquals(flatDTO.getFlatNum(), result.get(0).getFlatNum());
    }
}


