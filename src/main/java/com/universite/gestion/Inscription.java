package com.universite.gestion;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity public class Inscription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    @ManyToOne @NotNull public Etudiant etudiant;
    @ManyToOne @NotNull public Formation formation;
}
