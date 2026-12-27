package com.universite.gestion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    @org.springframework.data.jpa.repository.Query("""
        select e from Etudiant e
        where lower(e.nom) like lower(concat('%', :nom, '%'))
          and (:formation = '' or exists (
              select i from Inscription i
              where i.etudiant = e and lower(i.formation.titre) like lower(concat('%', :formation, '%'))))
        """)
    java.util.List<Etudiant> rechercher(@org.springframework.data.repository.query.Param("nom") String nom,
                                        @org.springframework.data.repository.query.Param("formation") String formation);
}