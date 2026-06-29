package com.example.project;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GeneratedMockMvcFunctionalTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    void testget() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetall() throws Exception {
        mockMvc.perform(get("/all")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetget() throws Exception {
        mockMvc.perform(get("/get")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetprofile() throws Exception {
        mockMvc.perform(get("/profile")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostadd() throws Exception {
        mockMvc.perform(post("/add")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testputupdate() throws Exception {
        mockMvc.perform(get("/update")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testdeletedelete() throws Exception {
        mockMvc.perform(get("/delete")).andExpect(status().is2xxSuccessful());
    }
}
