package com.motherhood.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class PregnancyDTO {
    private Long id;

    @NotBlank(message = "Mom name is required and cannot be empty")
    private String momName;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    private boolean postpartum;
    private LocalDate birthDate;

    public PregnancyDTO() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMomName() { return momName; }
    public void setMomName(String momName) { this.momName = momName; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public boolean isPostpartum() { return postpartum; }
    public void setPostpartum(boolean postpartum) { this.postpartum = postpartum; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
}