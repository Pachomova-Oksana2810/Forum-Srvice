package cohort_65.java.forumservice.account.controller;

import cohort_65.java.forumservice.account.dto.RegisterUserDto;
import cohort_65.java.forumservice.account.dto.UpdateUserDto;
import cohort_65.java.forumservice.account.dto.UserDto;
import cohort_65.java.forumservice.account.model.Role;
import cohort_65.java.forumservice.account.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    AccountService accountService;

    @Test
    void register() throws Exception {
        RegisterUserDto registerDto = new RegisterUserDto("user1", "password123", "John", "Doe");
        UserDto userDto = UserDto.builder()
                .login("user1")
                .firstName("John")
                .lastName("Doe")
                .roles(Set.of())
                .build();
        
        Mockito.when(accountService.register(any(RegisterUserDto.class))).thenReturn(userDto);

        mockMvc.perform(post("/account/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registerDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("user1"))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"));
    }

    @Test
    void removeUser() throws Exception {
        String login = "user1";
        
        Mockito.doNothing().when(accountService).removeUser(login);

        mockMvc.perform(delete("/account/user/{login}", login))
                .andExpect(status().isOk());
        
        Mockito.verify(accountService).removeUser(login);
    }

    @Test
    void getUser() throws Exception {
        String login = "user1";
        UserDto userDto = UserDto.builder()
                .login("user1")
                .firstName("John")
                .lastName("Doe")
                .roles(Set.of(Role.USER))
                .build();
        
        Mockito.when(accountService.getUser(login)).thenReturn(userDto);

        mockMvc.perform(get("/account/user/{login}", login))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("user1"))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"));
    }

    @Test
    void updateUser() throws Exception {
        String login = "user1";
        UpdateUserDto updateDto = new UpdateUserDto("Jane", "Smith");
        UserDto updatedUser = UserDto.builder()
                .login("user1")
                .firstName("Jane")
                .lastName("Smith")
                .roles(Set.of(Role.USER))
                .build();
        
        Mockito.when(accountService.updateUser(anyString(), any(UpdateUserDto.class))).thenReturn(updatedUser);

        mockMvc.perform(put("/account/user/{login}", login)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("user1"))
                .andExpect(jsonPath("$.firstName").value("Jane"))
                .andExpect(jsonPath("$.lastName").value("Smith"));
    }

    @Test
    void addRole() throws Exception {
        String login = "user1";
        Role role = Role.ADMIN;
        UserDto userWithRole = UserDto.builder()
                .login("user1")
                .firstName("John")
                .lastName("Doe")
                .roles(Set.of(Role.USER, Role.ADMIN))
                .build();
        
        Mockito.when(accountService.addRole(login, role)).thenReturn(userWithRole);

        mockMvc.perform(post("/account/user/{login}/role/{role}", login, role))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("user1"))
                .andExpect(jsonPath("$.roles").isArray());
    }

    @Test
    void removeRole() throws Exception {
        String login = "user1";
        Role role = Role.USER;
        UserDto userWithoutRole = UserDto.builder()
                .login("user1")
                .firstName("John")
                .lastName("Doe")
                .roles(Set.of(Role.MODERATOR))
                .build();
        
        Mockito.when(accountService.removeRole(login, role)).thenReturn(userWithoutRole);

        mockMvc.perform(delete("/account/user/{login}/role/{role}", login, role))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("user1"))
                .andExpect(jsonPath("$.roles").isArray());
    }

    // ========== НЕГАТИВНЫЕ ТЕСТЫ ==========

    @Test
    void register_InvalidData_ReturnsOk() throws Exception {
        // Пустой DTO
        RegisterUserDto emptyDto = new RegisterUserDto();
        
        mockMvc.perform(post("/account/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(emptyDto)))
                .andExpect(status().isOk()); // Spring Boot не валидирует без аннотаций
    }

    @Test
    void updateUser_InvalidJson_ReturnsBadRequest() throws Exception {
        String login = "user1";
        String invalidJson = "{ invalid json }";

        mockMvc.perform(put("/account/user/{login}", login)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void register_InvalidJson_ReturnsBadRequest() throws Exception {
        String invalidJson = "{ invalid json }";

        mockMvc.perform(post("/account/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void addRole_InvalidRole_ReturnsBadRequest() throws Exception {
        String login = "user1";
        String invalidRole = "INVALID_ROLE";

        mockMvc.perform(post("/account/user/{login}/role/{role}", login, invalidRole))
                .andExpect(status().isBadRequest());
    }

    @Test
    void removeRole_InvalidRole_ReturnsBadRequest() throws Exception {
        String login = "user1";
        String invalidRole = "INVALID_ROLE";

        mockMvc.perform(delete("/account/user/{login}/role/{role}", login, invalidRole))
                .andExpect(status().isBadRequest());
    }
}