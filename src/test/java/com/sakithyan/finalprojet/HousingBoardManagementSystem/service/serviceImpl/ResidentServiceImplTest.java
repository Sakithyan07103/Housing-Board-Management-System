package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.FlatDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ResidentDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.flatexceptions.FlatDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentAlreadyExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ResidentMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ResidentServiceImplTest {

    @InjectMocks
    private ResidentServiceImpl residentService;

    @Mock
    private ResidentDAO residentDAO;

    @Mock
    private FlatDAO flatDAO;

    @Mock
    private ResidentMapper residentMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private MyResidentDetailService myResidentDetailService;

    private Resident resident;
    private ResidentDTO residentDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        resident = ResidentTestFactory.createResident();

        residentDTO = new ResidentDTO(
                resident.getResidentId(),
                resident.getResidentName(),
                "password123",
                resident.getResidentMail(),
                resident.getResidentPhoneNumber(),
                resident.getGender(),
                resident.getDateOfBirth(),
                101,
                resident.getMoveInDate(),
                resident.isActive()
        );
    }

    @Test
    void testCreateResident_Success() {
        when(residentDAO.checkResidentExist(resident.getResidentId())).thenReturn(false);
        when(residentMapper.ResidentDTOToResident(residentDTO)).thenReturn(resident);
        when(passwordEncoder.encode("password123")).thenReturn(resident.getResidentPassword());
        when(residentDAO.createResident(any(Resident.class))).thenReturn(resident);
        when(residentMapper.ResidentToResidentDTO(resident)).thenReturn(residentDTO);

        ResidentDTO result = residentService.createResident(residentDTO);

        assertNotNull(result);
        assertEquals("John Doe", result.getResidentName());
        verify(residentDAO, times(1)).createResident(any(Resident.class));
    }

    @Test
    void testCreateResident_AlreadyExists() {
        when(residentDAO.checkResidentExist(resident.getResidentId())).thenReturn(true);

        assertThrows(ResidentAlreadyExist.class,
                () -> residentService.createResident(residentDTO));
    }

    @Test
    void testFindAllResidents() {
        when(residentDAO.findAllResidents()).thenReturn(List.of(resident));
        when(residentMapper.ResidentToResidentDTO(resident)).thenReturn(residentDTO);

        List<ResidentDTO> result = residentService.findAllResidents();

        assertEquals(1, result.size());
        assertEquals("John Doe", result.get(0).getResidentName());
    }

    @Test
    void testUpdateResidentDetails_Success() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("John Doe", null));

        when(residentDAO.findByResidentName("John Doe")).thenReturn(resident);
        when(passwordEncoder.encode("password123")).thenReturn(resident.getResidentPassword());
        when(residentDAO.createResident(resident)).thenReturn(resident);
        when(residentMapper.ResidentToResidentDTO(resident)).thenReturn(residentDTO);

        ResidentDTO result = residentService.updateResidentDetails(residentDTO);

        assertNotNull(result);
        verify(residentDAO).createResident(any(Resident.class));
    }

    @Test
    void testUpdateResidentDetails_ResidentNotFound() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("Jane Doe", null));

        when(residentDAO.findByResidentName("Jane Doe")).thenReturn(null);

        assertThrows(ResidentDoesNotExist.class,
                () -> residentService.updateResidentDetails(residentDTO));
    }

    @Test
    void testRemoveResident_Success() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("John Doe", null));

        Flat flat = new Flat();
        flat.setFlatNum(101);

        when(residentDAO.findByResidentName("John Doe")).thenReturn(resident);
        when(flatDAO.findFlatByResidentId(resident.getResidentId())).thenReturn(flat);

        residentService.removeResident();

        verify(flatDAO).createFlat(flat);
        verify(residentDAO).deleteResidentById(resident.getResidentId());
    }

    @Test
    void testRemoveResident_NotFound() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("Jane Doe", null));

        when(residentDAO.findByResidentName("Jane Doe")).thenReturn(null);

        assertThrows(ResidentDoesNotExist.class, () -> residentService.removeResident());
    }

    @Test
    void testUpdateFlatResident_Success() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("John Doe", null));

        Flat flat = new Flat();
        flat.setFlatNum(202);

        when(residentDAO.findByResidentName("John Doe")).thenReturn(resident);
        when(flatDAO.existFlatNum(202)).thenReturn(true);
        when(flatDAO.findFlatByNum(202)).thenReturn(flat);
        when(residentDAO.createResident(resident)).thenReturn(resident);
        when(residentMapper.ResidentToResidentDTO(resident)).thenReturn(residentDTO);

        ResidentDTO result = residentService.updateFlatResident(202);

        assertNotNull(result);
        verify(residentDAO).createResident(resident);
    }

    @Test
    void testUpdateFlatResident_FlatNotExist() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("John Doe", null));

        when(residentDAO.findByResidentName("John Doe")).thenReturn(resident);
        when(flatDAO.existFlatNum(202)).thenReturn(false);

        assertThrows(FlatDoesNotExist.class, () -> residentService.updateFlatResident(202));
    }
}

