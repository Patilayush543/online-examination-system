package com.example.onlineexaminationsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class RegistrationControllerTest {

    @BeforeEach
    void clearStudents() {
        RegistrationController.students.clear();
    }

    @Test
    void initializesAdminWithConfiguredPassword() {
        RegistrationController controller = new RegistrationController("configured-password");

        controller.initializeAdmin();

        assertEquals("configured-password",
                RegistrationController.students.get("admin").getPassword());
    }

    @Test
    void doesNotInitializeAdminWithoutConfiguredPassword() {
        RegistrationController controller = new RegistrationController("");

        controller.initializeAdmin();

        assertNull(RegistrationController.students.get("admin"));
    }

    @Test
    void preventsRegistrationWithReservedAdminUsername() throws Exception {
        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(new RegistrationController(""))
                .build();

        mockMvc.perform(post("/register")
                        .param("fullname", "Administrator")
                        .param("email", "admin@example.com")
                        .param("username", "admin")
                        .param("password", "password")
                        .param("confirmPassword", "password"))
                .andExpect(status().isOk())
                .andExpect(view().name("registration"))
                .andExpect(model().attribute("error", "That username is reserved."));

        assertNull(RegistrationController.students.get("admin"));
    }
}
