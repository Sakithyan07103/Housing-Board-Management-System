package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.VisitorDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ResidentTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.VisitorTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.VisitorDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.exception.residentexceptions.ResidentDoesNotExist;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.VisitorMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VisitorServiceImplTest {

    @InjectMocks
    private VisitorServiceImpl visitorService;

    @Mock
    private VisitorDAO visitorDAO;

    @Mock
    private ResidentDAO residentDAO;

    @Mock
    private VisitorMapper visitorMapper;

    @Mock
    private Authentication authentication;

    @Mock
    private SecurityContext securityContext;

    private Resident resident;
    private Visitor visitor;
    private VisitorDTO visitorDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        SecurityContextHolder.setContext(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("testResident");

        resident = ResidentTestFactory.createResident();

        visitor = VisitorTestFactory.createVisitor(resident);

        visitorDTO = new VisitorDTO(
                visitor.getVisitorId(),
                visitor.getVisitorName(),
                visitor.getVisitorEntryTime(),
                visitor.getVisitorExitTime(),
                resident.getResidentId()
        );
    }

    @Test
    void testInsertVisitor_Success() {
        when(residentDAO.findByResidentName("testResident")).thenReturn(resident);
        when(visitorMapper.visitorDTOToVisitor(visitorDTO)).thenReturn(visitor);
        when(visitorDAO.insertVisitor(visitor)).thenReturn(visitor);
        when(visitorMapper.visitorToVisitorDTO(visitor)).thenReturn(visitorDTO);

        VisitorDTO result = visitorService.insertVisitor(visitorDTO);

        assertNotNull(result);
        assertEquals(visitorDTO.getVisitorName(), result.getVisitorName());
        verify(visitorDAO, times(1)).insertVisitor(visitor);
    }

    @Test
    void testInsertVisitor_ResidentNotFound() {
        when(residentDAO.findByResidentName("testResident")).thenReturn(null);

        assertThrows(ResidentDoesNotExist.class, () -> visitorService.insertVisitor(visitorDTO));
    }

    @Test
    void testGetVisitorsByResident_Success() {
        when(residentDAO.findByResidentName("testResident")).thenReturn(resident);
        when(visitorDAO.getVisitorsByResident(resident.getResidentId())).thenReturn(List.of(visitor));
        when(visitorMapper.visitorToVisitorDTO(visitor)).thenReturn(visitorDTO);

        List<VisitorDTO> result = visitorService.getVisitorsByResident();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(visitorDTO.getVisitorName(), result.get(0).getVisitorName());
    }

    @Test
    void testGetVisitorsByResident_ResidentNotFound() {
        when(residentDAO.findByResidentName("testResident")).thenReturn(null);

        assertThrows(ResidentDoesNotExist.class, () -> visitorService.getVisitorsByResident());
    }

    @Test
    void testGetVisitorsByDate_Success() {
        LocalDate date = LocalDate.now();
        when(visitorDAO.getVisitorsByDate(date)).thenReturn(List.of(visitor));
        when(visitorMapper.visitorToVisitorDTO(visitor)).thenReturn(visitorDTO);

        List<VisitorDTO> result = visitorService.getVisitorsByDate(date);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(visitorDTO.getVisitorName(), result.get(0).getVisitorName());
    }
}
