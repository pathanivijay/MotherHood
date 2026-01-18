package com.motherhood.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class JournalEntryDTO {
    private Long id;
    private LocalDate date;

    @NotBlank(message = "Mood is required and cannot be empty")
    private String mood;

    @NotBlank(message = "Please describe your symptoms, even if they are 'None'")
    private String symptoms;

    private String notes;
    private Long pregnancyId;

    public JournalEntryDTO() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }
    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public Long getPregnancyId() { return pregnancyId; }
    public void setPregnancyId(Long pregnancyId) { this.pregnancyId = pregnancyId; }
}