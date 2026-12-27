package com.universite.gestion;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity public class Etudiant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    @NotBlank(message = "Le nom est obligatoire") public String nom;
    @NotBlank @Email @Column(unique = true) public String email;
}
