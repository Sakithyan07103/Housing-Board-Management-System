package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.VisitorDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.VisitorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/visitor")
public class VisitorController {

    @Autowired
    VisitorServiceImpl visitorService;

    @PostMapping("")
    public VisitorDTO insertVisitor(@RequestBody VisitorDTO visitorDTO) {
        return visitorService.insertVisitor(visitorDTO);
    }

    @GetMapping("")
    public List<VisitorDTO> getVisitorsByResident() {
        return visitorService.getVisitorsByResident();
    }

    @GetMapping("/{date}")
    public List<VisitorDTO> getVisitorsByDate(@PathVariable
                                                  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return visitorService.getVisitorsByDate(date);
    }
}
