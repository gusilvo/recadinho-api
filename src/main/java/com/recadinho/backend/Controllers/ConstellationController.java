package com.recadinho.backend.Controllers;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.recadinho.backend.Models.NewStarDTO;
import com.recadinho.backend.Models.Constellation.ConstellationDTO;
import com.recadinho.backend.Services.ConstellationService;

@RestController
@RequestMapping("/api/constellation")
public class ConstellationController {

    private final ConstellationService constellationService;

    public ConstellationController(ConstellationService constellationService) {
        this.constellationService = constellationService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ConstellationDTO> getConstellation(@PathVariable UUID id) {
        Optional<ConstellationDTO> constellation = constellationService.getConstellation(id.toString());
        if (constellation.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(constellation.get());
    }

    @GetMapping("/new-star/{id}")
    public ResponseEntity<NewStarDTO> getNewStar(@PathVariable UUID id) {
        Optional<NewStarDTO> newStar = constellationService.getNewStar(id.toString());
        if (newStar.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(newStar.get());
    }
}
