Feature: Gestion des etudiants par la page web

  Scenario: Ajouter un etudiant
    Given la page UniFlow est ouverte
    When j'ajoute "Selenium Test" avec l'email "selenium@univ.ma"
    Then la page affiche "Selenium Test"

  Scenario: Refuser un email en double
    Given la page UniFlow est ouverte
    When j'ajoute "Premier" avec l'email "double@univ.ma"
    Then la page affiche "Premier"
    When j'ajoute "Second" avec l'email "double@univ.ma"
    Then la page affiche "Doublon"
