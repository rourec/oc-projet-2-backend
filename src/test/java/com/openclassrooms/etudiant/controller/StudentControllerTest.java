package com.openclassrooms.etudiant.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.openclassrooms.etudiant.dto.StudentDTO;
import com.openclassrooms.etudiant.entities.User;
import com.openclassrooms.etudiant.repository.StudentRepository;
import com.openclassrooms.etudiant.repository.UserRepository;
import com.openclassrooms.etudiant.service.JwtService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Testcontainers
class StudentControllerTest {

    @Container
    static MySQLContainer<?> mySQLContainer = new MySQLContainer<>("mysql:8.4");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @DynamicPropertySource
    static void configureTestProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mySQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", mySQLContainer::getUsername);
        registry.add("spring.datasource.password", mySQLContainer::getPassword);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create");
    }

    @AfterEach
    void cleanDatabase() {
        studentRepository.deleteAll();
        userRepository.deleteAll();
    }

    private String generateBearerToken() {
        User user = new User();
        user.setFirstName("Test");
        user.setLastName("User");
        user.setLogin("test.user");
        user.setPassword(passwordEncoder.encode("password"));

        User savedUser = userRepository.save(user);

        UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                .username(savedUser.getLogin())
                .password(savedUser.getPassword())
                .authorities(savedUser.getAuthorities())
                .build();

        return "Bearer " + jwtService.generateToken(userDetails);
    }

    private StudentDTO createStudentDto(String firstName, String lastName, String email) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setFirstName(firstName);
        studentDTO.setLastName(lastName);
        studentDTO.setEmail(email);
        return studentDTO;
    }

    @Test
    void createStudentSuccessful() throws Exception {
        String token = generateBearerToken();
        StudentDTO studentDTO = createStudentDto("Jean", "Dupont", "jean.dupont@test.fr");

        mockMvc.perform(post("/api/students")
                        .header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.firstName").value("Jean"))
                .andExpect(jsonPath("$.lastName").value("Dupont"))
                .andExpect(jsonPath("$.email").value("jean.dupont@test.fr"));
    }

    @Test
    void findAllStudentsSuccessful() throws Exception {
        String token = generateBearerToken();
        StudentDTO studentDTO = createStudentDto("Jean", "Dupont", "jean.dupont@test.fr");

        mockMvc.perform(post("/api/students")
                        .header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/students")
                        .header("Authorization", token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("Jean"))
                .andExpect(jsonPath("$[0].lastName").value("Dupont"))
                .andExpect(jsonPath("$[0].email").value("jean.dupont@test.fr"));
    }

    @Test
    void findStudentByIdSuccessful() throws Exception {
        String token = generateBearerToken();
        StudentDTO studentDTO = createStudentDto("Jean", "Dupont", "jean.dupont@test.fr");

        String response = mockMvc.perform(post("/api/students")
                        .header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        StudentDTO createdStudent = objectMapper.readValue(response, StudentDTO.class);

        mockMvc.perform(get("/api/students/" + createdStudent.getId())
                        .header("Authorization", token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(createdStudent.getId()))
                .andExpect(jsonPath("$.firstName").value("Jean"));
    }

    @Test
    void updateStudentSuccessful() throws Exception {
        String token = generateBearerToken();
        StudentDTO studentDTO = createStudentDto("Jean", "Dupont", "jean.dupont@test.fr");

        String response = mockMvc.perform(post("/api/students")
                        .header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        StudentDTO createdStudent = objectMapper.readValue(response, StudentDTO.class);
        StudentDTO updateDTO = createStudentDto("Jean", "Martin", "jean.martin@test.fr");

        mockMvc.perform(put("/api/students/" + createdStudent.getId())
                        .header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(createdStudent.getId()))
                .andExpect(jsonPath("$.lastName").value("Martin"))
                .andExpect(jsonPath("$.email").value("jean.martin@test.fr"));
    }

    @Test
    void deleteStudentSuccessful() throws Exception {
        String token = generateBearerToken();
        StudentDTO studentDTO = createStudentDto("Jean", "Dupont", "jean.dupont@test.fr");

        String response = mockMvc.perform(post("/api/students")
                        .header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        StudentDTO createdStudent = objectMapper.readValue(response, StudentDTO.class);

        mockMvc.perform(delete("/api/students/" + createdStudent.getId())
                        .header("Authorization", token))
                .andExpect(status().isNoContent());
    }
}
