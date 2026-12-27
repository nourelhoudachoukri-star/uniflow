package com.universite.gestion;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class EtudiantApiTest {
    @Autowired MockMvc mvc;

    private void ajouter(String nom, String email, int code) throws Exception {
        String json = "{\"nom\":\"" + nom + "\",\"email\":\"" + email + "\"}";
        mvc.perform(post("/api/etudiants").contentType("application/json").content(json))
           .andExpect(status().is(code));
    }
    @Test void refuserNomVide() throws Exception { ajouter("", "a@univ.ma", 400); }
    @Test void refuserDoublon() throws Exception {
        ajouter("Sara", "sara@univ.ma", 201);
        ajouter("Autre", "sara@univ.ma", 409);
    }
}
