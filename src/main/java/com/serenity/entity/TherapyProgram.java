package com.serenity.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "therapy_programs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TherapyProgram {
    
    @Id
    @Column(name = "program_id", length = 10)
    private String programId; // e.g., MT1001

    @Column(name = "program_name", nullable = false)
    private String programName;

    @Column(nullable = false)
    private String duration;

    @Column(nullable = false)
    private Double fee;

    @ManyToMany(mappedBy = "programs")
    @ToString.Exclude // Prevent circular reference in toString
    private Set<Therapist> therapists = new HashSet<>();
    
    @ManyToMany(mappedBy = "enrolledPrograms")
    @ToString.Exclude
    private Set<Patient> enrolledPatients = new HashSet<>();
}
