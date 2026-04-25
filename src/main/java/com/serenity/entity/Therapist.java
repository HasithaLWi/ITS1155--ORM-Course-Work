package com.serenity.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "therapists")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Therapist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "therapist_code", unique = true, nullable = false, length = 20)
    private String therapistCode;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String email;

    @Column(name = "phone", length = 15)
    private String phone;

    @Column(name = "specialization", length = 200)
    private String specialization;

    @Column(name = "qualification", length = 200)
    private String qualification;

    @Column(name = "available")
    @Builder.Default
    private boolean available = true;

    @OneToMany(mappedBy = "therapist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<TherapySession> therapySessions;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "therapist_programs",
        joinColumns = @JoinColumn(name = "therapist_id"),
        inverseJoinColumns = @JoinColumn(name = "program_id")
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<TherapyProgram> therapyPrograms;
}
