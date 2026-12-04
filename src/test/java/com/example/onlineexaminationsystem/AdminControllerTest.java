package com.example.onlineexaminationsystem;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class AdminControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(
                new AdminController(new QuestionService())).build();
    }

    @Test
    void getSubjectsRedirectsAdminToSubjectForm() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("username", "admin");

        mockMvc.perform(get("/admin/subjects").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/questions#subject-form"));
    }

    @Test
    void getSubjectsRedirectsUnauthenticatedUserToLogin() throws Exception {
        mockMvc.perform(get("/admin/subjects"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }
}
