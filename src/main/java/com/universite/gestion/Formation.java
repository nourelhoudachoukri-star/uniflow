package com.universite.gestion;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity public class Formation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    @NotBlank public String titre;
    @Min(1) public int duree;
}
