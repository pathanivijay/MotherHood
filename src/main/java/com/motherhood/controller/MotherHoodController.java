package com.motherhood.controller;

import com.motherhood.dto.JournalEntryDTO;
import com.motherhood.dto.PregnancyDTO;
import com.motherhood.dto.SupportRequestDTO;
import com.motherhood.service.PregnancyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "MotherHood API", description = "Endpoints for Pregnancy Management and AI Support")
public class MotherHoodController {

    private final PregnancyService pregnancyService;

    public MotherHoodController(PregnancyService pregnancyService) {
        this.pregnancyService = pregnancyService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("MotherHood Backend is live on port 8081");
    }

    @PostMapping("/pregnancy")
    @Operation(summary = "Create Pregnancy Profile")
    public ResponseEntity<PregnancyDTO> createPregnancy(@Valid @RequestBody PregnancyDTO dto) {
        return ResponseEntity.ok(pregnancyService.createPregnancy(dto));
    }

    @GetMapping("/pregnancy/{id}")
    @Operation(summary = "Get Pregnancy Details")
    public ResponseEntity<PregnancyDTO> getPregnancy(@PathVariable Long id) {
        return ResponseEntity.ok(pregnancyService.getPregnancy(id));
    }

    @PutMapping("/pregnancy/{id}")
    @Operation(summary = "Update Pregnancy Profile")
    public ResponseEntity<PregnancyDTO> updatePregnancy(@PathVariable Long id, @Valid @RequestBody PregnancyDTO dto) {
        return ResponseEntity.ok(pregnancyService.updatePregnancy(id, dto));
    }

    @GetMapping("/pregnancy/{id}/weekly-update")
    @Operation(summary = "Get AI Weekly Guidance")
    public ResponseEntity<String> getWeeklyUpdate(@PathVariable Long id) {
        return ResponseEntity.ok(pregnancyService.getWeeklyUpdate(id));
    }

    @PostMapping("/pregnancy/{id}/journal")
    @Operation(summary = "Add Journal Entry")
    public ResponseEntity<JournalEntryDTO> createJournalEntry(@PathVariable Long id, @Valid @RequestBody JournalEntryDTO dto) {
        return ResponseEntity.ok(pregnancyService.createJournalEntry(id, dto));
    }

    @GetMapping("/pregnancy/{id}/journal")
    @Operation(summary = "Get All Journal Entries for a Profile")
    public ResponseEntity<List<JournalEntryDTO>> getJournalEntries(@PathVariable Long id) {
        return ResponseEntity.ok(pregnancyService.getJournalEntries(id));
    }

    @PostMapping("/pregnancy/{id}/support")
    @Operation(summary = "Get Supportive AI Response")
    public ResponseEntity<String> getSupportiveResponse(@PathVariable Long id, @RequestBody SupportRequestDTO dto) {
        return ResponseEntity.ok(pregnancyService.getSupportiveResponse(id, dto.getMessage()));
    }
}