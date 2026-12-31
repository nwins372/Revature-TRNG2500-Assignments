package com.example.student;

import com.example.student.controller.StudentController;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = StudentIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("RULE-001 - name at minimum and maximum lengths is accepted")
    void nameAtMinimumAndMaximumLengthsIsAccepted() throws Exception {
        assertCreated("abc", 20, "minimum@example.com");
        assertCreated("abcdefghijklmnopqrstuvwxy", 20, "maximum@example.com");
    }

    @Test
    @DisplayName("RULE-001 - missing name and names outside 3-30 characters are rejected")
    void invalidNamesAreRejectedWithoutChangingStorage() throws Exception {
        assertRejectedPost(new Student(null, null, 20, "missing@example.com"), 400);
        assertRejectedPost(new Student(null, "ab", 20, "short@example.com"), 400);
        assertRejectedPost(new Student(null, "abcdefghijklmnopqrstuvwxyz12345", 20, "long@example.com"), 400);
    }

    @Test
    @DisplayName("RULE-002 - ages at minimum and maximum boundaries are accepted")
    void ageAtMinimumAndMaximumBoundariesIsAccepted() throws Exception {
        assertCreated("Minimum Age", 18, "age18@example.com");
        assertCreated("Maximum Age", 60, "age60@example.com");
    }

    @Test
    @DisplayName("RULE-002 - ages immediately outside 18-60 boundaries are rejected")
    void agesOutsideBoundariesAreRejectedWithoutChangingStorage() throws Exception {
        assertRejectedPost(new Student(null, "Too Young", 17, "young@example.com"), 400);
        assertRejectedPost(new Student(null, "Too Old", 61, "old@example.com"), 400);
    }

    @Test
    @DisplayName("RULE-003 - valid email is accepted")
    void validEmailIsAccepted() throws Exception {
        assertCreated("Valid Email", 20, "valid.email@example.com");
    }

    @Test
    @DisplayName("RULE-003 - missing and malformed emails are rejected")
    void invalidEmailsAreRejectedWithoutChangingStorage() throws Exception {
        assertRejectedPost(new Student(null, "Missing Email", 20, null), 400);
        assertRejectedPost(new Student(null, "Malformed Email", 20, "not-an-email"), 400);
    }

    @Test
    @DisplayName("RULE-004 - duplicate email is rejected case-insensitively")
    void duplicateEmailIsRejectedCaseInsensitivelyWithoutChangingStorage() throws Exception {
        assertCreated("First Student", 20, "duplicate@example.com");
        assertRejectedPost(new Student(null, "Second Student", 21, "DUPLICATE@example.com"), 409);
    }

    @Test
    @DisplayName("RULE-005 - generated IDs are unique")
    void generatedIdsAreUnique() throws Exception {
        JsonNode first = postAndReadStudent("First Student", 20, "first-id@example.com");
        JsonNode second = postAndReadStudent("Second Student", 21, "second-id@example.com");

        assertTrue(first.path("id").isIntegralNumber());
        assertTrue(second.path("id").isIntegralNumber());
        assertNotEquals(first.path("id").asLong(), second.path("id").asLong());
    }

    @Test
    @DisplayName("RULE-006 - existing IDs are retrieved and deleted; missing IDs return 404")
    void missingStudentRequestsReturnNotFoundWithoutChangingStorage() throws Exception {
        JsonNode student = postAndReadStudent("Existing Student", 20, "existing-id@example.com");
        long id = student.path("id").asLong();

        mockMvc.perform(get("/students/" + id))
                .andExpect(status().isOk());
        mockMvc.perform(delete("/students/" + id))
                .andExpect(status().isNoContent());

        assertRejectedRequest(get("/students/999"), 404);
        assertRejectedRequest(delete("/students/999"), 404);
    }

    @Test
    @DisplayName("RULE-007 - rejected requests do not change existing student records")
    void rejectedRequestDoesNotChangeExistingRecords() throws Exception {
        assertCreated("Existing Student", 20, "existing@example.com");
        assertRejectedPost(new Student(null, "Rejected Student", 17, "rejected@example.com"), 400);

        JsonNode students = getStudents();
        assertEquals(1, students.size());
        assertEquals("Existing Student", students.get(0).path("name").asText());
        assertEquals(20, students.get(0).path("age").asInt());
        assertEquals("existing@example.com", students.get(0).path("email").asText());
    }

    private void assertCreated(String name, int age, String email) throws Exception {
        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Student(null, name, age, email))))
                .andExpect(status().isCreated());
    }

    private JsonNode postAndReadStudent(String name, int age, String email) throws Exception {
        String response = mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Student(null, name, age, email))))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readTree(response);
    }

    private void assertRejectedPost(Student student, int expectedStatus) throws Exception {
        JsonNode before = getStudents();
        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().is(expectedStatus));
        JsonNode after = getStudents();
        assertEquals(before, after);
    }

    private void assertRejectedRequest(org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder request,
                                       int expectedStatus) throws Exception {
        JsonNode before = getStudents();
        mockMvc.perform(request).andExpect(status().is(expectedStatus));
        assertEquals(before, getStudents());
    }

    private JsonNode getStudents() throws Exception {
        String response = mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readTree(response);
    }

    @SpringBootConfiguration
    @EnableAutoConfiguration
    @Import({StudentController.class, StudentService.class, StudentRepository.class})
    static class TestApplication {
    }
}
