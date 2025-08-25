package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.FlatDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.FlatServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flat")
public class FlatController {

    @Autowired
    FlatServiceImpl flatService;

    @PostMapping("")
    public ResponseEntity<FlatDTO> createFlat(@RequestBody FlatDTO flatDTO) {
        return ResponseEntity.ok(flatService.createFlat(flatDTO));
    }

    @GetMapping("")
    public ResponseEntity<List<FlatDTO>> getAllOccupiedFlats() {
        return ResponseEntity.ok(flatService.getAllOccupiedFlats());
    }

    @PutMapping("")
    public ResponseEntity<FlatDTO> updateFlat(@RequestBody FlatDTO flatDTO) {
        return ResponseEntity.ok(flatService.updateFlat(flatDTO));
    }
}
