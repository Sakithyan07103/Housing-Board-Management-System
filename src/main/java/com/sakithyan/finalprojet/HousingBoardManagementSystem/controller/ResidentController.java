package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ResidentDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ResidentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resident")
public class ResidentController {

    @Autowired
    ResidentServiceImpl residentService;

    @PostMapping("")
    public ResidentDTO createResident(@RequestBody ResidentDTO residentDTO) {
        return residentService.createResident(residentDTO);
    }

    @GetMapping("")
    public List<ResidentDTO> findAllResidents() {
        return residentService.findAllResidents();
    }

    @PutMapping("")
    public ResidentDTO updateResidentDetails(@RequestBody ResidentDTO residentDTO) {
        return residentService.updateResidentDetails(residentDTO);
    }

    @DeleteMapping("")
    public void removeResidentById() {
        residentService.removeResident();
    }

    @PutMapping("/{newFlatNum}")
    public ResidentDTO updateFlatResident(@PathVariable int newFlatNum) {
        return  residentService.updateFlatResident(newFlatNum);
    }
}
