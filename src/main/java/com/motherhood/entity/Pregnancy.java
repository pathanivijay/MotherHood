package com.motherhood.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pregnancies")
public class Pregnancy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dueDate;
    private boolean isPostpartum = false;
    private LocalDate birthDate;
    private String momName;

    public Pregnancy() {}

    public Pregnancy(Long id, LocalDate dueDate, boolean isPostpartum, LocalDate birthDate, String momName) {
        this.id = id;
        this.dueDate = dueDate;
        this.isPostpartum = isPostpartum;
        this.birthDate = birthDate;
        this.momName = momName;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public boolean isPostpartum() { return isPostpartum; }
    public void setPostpartum(boolean postpartum) { isPostpartum = postpartum; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getMomName() { return momName; }
    public void setMomName(String momName) { this.momName = momName; }
}