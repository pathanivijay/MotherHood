package com.motherhood.service;

import com.motherhood.dto.JournalEntryDTO;
import com.motherhood.dto.PregnancyDTO;
import com.motherhood.entity.JournalEntry;
import com.motherhood.entity.Pregnancy;
import com.motherhood.repository.JournalEntryRepository;
import com.motherhood.repository.PregnancyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PregnancyService {

    private final PregnancyRepository pregnancyRepository;
    private final JournalEntryRepository journalEntryRepository;
    private final AiService aiService;

    public PregnancyService(PregnancyRepository pregnancyRepository,
                            JournalEntryRepository journalEntryRepository,
                            AiService aiService) {
        this.pregnancyRepository = pregnancyRepository;
        this.journalEntryRepository = journalEntryRepository;
        this.aiService = aiService;
    }

    public PregnancyDTO createPregnancy(PregnancyDTO dto) {
        Pregnancy pregnancy = mapToEntity(dto);
        pregnancy = pregnancyRepository.save(pregnancy);
        return mapToDTO(pregnancy);
    }

    public PregnancyDTO getPregnancy(Long id) {
        Pregnancy pregnancy = pregnancyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pregnancy not found"));
        return mapToDTO(pregnancy);
    }

    public PregnancyDTO updatePregnancy(Long id, PregnancyDTO dto) {
        Pregnancy pregnancy = pregnancyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pregnancy not found"));

        pregnancy.setDueDate(dto.getDueDate());
        pregnancy.setPostpartum(dto.isPostpartum());
        pregnancy.setBirthDate(dto.getBirthDate());
        pregnancy.setMomName(dto.getMomName());

        pregnancy = pregnancyRepository.save(pregnancy);
        return mapToDTO(pregnancy);
    }

    public void deletePregnancy(Long id) {
        pregnancyRepository.deleteById(id);
    }

    public String getWeeklyUpdate(Long pregnancyId) {
        Pregnancy pregnancy = pregnancyRepository.findById(pregnancyId)
                .orElseThrow(() -> new RuntimeException("Pregnancy not found"));
        return aiService.getWeeklyUpdate(pregnancy.getDueDate());
    }

    public JournalEntryDTO createJournalEntry(Long pregnancyId, JournalEntryDTO dto) {
        Pregnancy pregnancy = pregnancyRepository.findById(pregnancyId)
                .orElseThrow(() -> new RuntimeException("Pregnancy not found"));
        JournalEntry entry = mapToJournalEntity(dto, pregnancy);
        entry = journalEntryRepository.save(entry);
        return mapToJournalDTO(entry);
    }

    public List<JournalEntryDTO> getJournalEntries(Long pregnancyId) {
        return journalEntryRepository.findByPregnancyId(pregnancyId).stream()
                .map(this::mapToJournalDTO)
                .collect(Collectors.toList());
    }

    public String getSupportiveResponse(Long pregnancyId, String userInput) {
        return aiService.getSupportiveResponse(userInput);
    }

    // --- Mappers ---

    private Pregnancy mapToEntity(PregnancyDTO dto) {
        Pregnancy pregnancy = new Pregnancy();
        pregnancy.setDueDate(dto.getDueDate());
        pregnancy.setPostpartum(dto.isPostpartum());
        pregnancy.setBirthDate(dto.getBirthDate());
        pregnancy.setMomName(dto.getMomName());
        return pregnancy;
    }

    private PregnancyDTO mapToDTO(Pregnancy pregnancy) {
        PregnancyDTO dto = new PregnancyDTO();
        dto.setId(pregnancy.getId());
        dto.setDueDate(pregnancy.getDueDate());
        dto.setPostpartum(pregnancy.isPostpartum());
        dto.setBirthDate(pregnancy.getBirthDate());
        dto.setMomName(pregnancy.getMomName());
        return dto;
    }

    private JournalEntry mapToJournalEntity(JournalEntryDTO dto, Pregnancy pregnancy) {
        JournalEntry entry = new JournalEntry();
        // Fallback to today if date is null
        entry.setDate(dto.getDate() != null ? dto.getDate() : LocalDate.now());
        entry.setMood(dto.getMood());
        entry.setSymptoms(dto.getSymptoms());
        entry.setNotes(dto.getNotes());
        entry.setPregnancy(pregnancy);
        return entry;
    }

    private JournalEntryDTO mapToJournalDTO(JournalEntry entry) {
        JournalEntryDTO dto = new JournalEntryDTO();
        dto.setId(entry.getId());
        dto.setDate(entry.getDate());
        dto.setMood(entry.getMood());
        dto.setSymptoms(entry.getSymptoms());
        dto.setNotes(entry.getNotes());
        if (entry.getPregnancy() != null) {
            dto.setPregnancyId(entry.getPregnancy().getId());
        }
        return dto;
    }
}