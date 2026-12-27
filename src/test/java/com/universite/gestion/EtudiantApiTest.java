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

    private int creer(String url, String json) throws Exception {
        String reponse = mvc.perform(post(url).contentType("application/json").content(json))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return com.jayway.jsonpath.JsonPath.read(reponse, "$.id");
    }

    @Test void rechercherParFormation() throws Exception {
        int e = creer("/api/etudiants", "{\"nom\":\"Lina\",\"email\":\"lina@univ.ma\"}");
        int f = creer("/api/formations", "{\"titre\":\"Cybersecurite\",\"duree\":2}");
        creer("/api/inscriptions", "{\"etudiant\":{\"id\":" + e + "},\"formation\":{\"id\":" + f + "}}");
        mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/api/etudiants?formation=cyber"))
                .andExpect(status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$[0].nom").value("Lina"));
    }
}