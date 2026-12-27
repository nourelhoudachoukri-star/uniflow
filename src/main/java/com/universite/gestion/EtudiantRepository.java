package com.universite.gestion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> { java.util.List<Etudiant> findByNomContainingIgnoreCase(String nom); }

