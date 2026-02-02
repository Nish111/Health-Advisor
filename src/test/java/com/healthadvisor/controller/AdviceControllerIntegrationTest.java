package com.healthadvisor.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AdviceControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAdvice_unauthenticated_returns403() throws Exception {
        mockMvc.perform(get("/api/advice"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getAdvice_noQuery_authenticated_returnsGenericMessage() throws Exception {
        mockMvc.perform(get("/api/advice"))
                .andExpect(status().isOk())
                .andExpect(content().string("General Health Tip: Stay hydrated and eat balanced meals."));
    }

    @Test
    @WithMockUser(roles = "USER")
    void getAdvice_validQuery_authenticated_returnsSpecificMessage() throws Exception {
        mockMvc.perform(get("/api/advice").param("query", "water"))
                .andExpect(status().isOk())
                .andExpect(content().string("Drink warm water when you wake up."));
    }
}
