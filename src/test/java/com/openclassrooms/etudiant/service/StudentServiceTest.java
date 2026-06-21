package com.openclassrooms.etudiant.service;

import com.openclassrooms.etudiant.dto.StudentDTO;
import com.openclassrooms.etudiant.entities.Student;
import com.openclassrooms.etudiant.mapper.StudentDtoMapper;
import com.openclassrooms.etudiant.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for StudentService.
 * These tests use Mockito to isolate the service from the database layer.
 */
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentDtoMapper studentDtoMapper;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentSuccessful() {
        // GIVEN
        StudentDTO inputDto = new StudentDTO();
        inputDto.setFirstName("Jean");
        inputDto.setLastName("Dupont");
        inputDto.setEmail("jean.dupont@test.fr");

        Student studentToSave = new Student();
        studentToSave.setFirstName("Jean");
        studentToSave.setLastName("Dupont");
        studentToSave.setEmail("jean.dupont@test.fr");

        Student savedStudent = new Student();
        savedStudent.setId(1L);
        savedStudent.setFirstName("Jean");
        savedStudent.setLastName("Dupont");
        savedStudent.setEmail("jean.dupont@test.fr");

        StudentDTO expectedDto = new StudentDTO();
        expectedDto.setId(1L);
        expectedDto.setFirstName("Jean");
        expectedDto.setLastName("Dupont");
        expectedDto.setEmail("jean.dupont@test.fr");

        when(studentRepository.existsByEmail(inputDto.getEmail())).thenReturn(false);
        when(studentDtoMapper.toEntity(inputDto)).thenReturn(studentToSave);
        when(studentRepository.save(studentToSave)).thenReturn(savedStudent);
        when(studentDtoMapper.toDto(savedStudent)).thenReturn(expectedDto);

        // WHEN
        StudentDTO result = studentService.create(inputDto);

        // THEN
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Jean", result.getFirstName());
        assertEquals("Dupont", result.getLastName());
        assertEquals("jean.dupont@test.fr", result.getEmail());

        verify(studentRepository).existsByEmail(inputDto.getEmail());
        verify(studentRepository).save(studentToSave);
    }

    @Test
    void findAllStudentsSuccessful() {
        // GIVEN
        Student student = new Student();
        student.setId(1L);
        student.setFirstName("Jean");
        student.setLastName("Dupont");
        student.setEmail("jean.dupont@test.fr");

        StudentDTO studentDto = new StudentDTO();
        studentDto.setId(1L);
        studentDto.setFirstName("Jean");
        studentDto.setLastName("Dupont");
        studentDto.setEmail("jean.dupont@test.fr");

        when(studentRepository.findAll()).thenReturn(List.of(student));
        when(studentDtoMapper.toDto(student)).thenReturn(studentDto);

        // WHEN
        List<StudentDTO> result = studentService.findAll();

        // THEN
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Jean", result.get(0).getFirstName());
        assertEquals("Dupont", result.get(0).getLastName());
        assertEquals("jean.dupont@test.fr", result.get(0).getEmail());

        verify(studentRepository).findAll();
    }

    @Test
    void findStudentByIdSuccessful() {
        // GIVEN
        Long studentId = 1L;

        Student student = new Student();
        student.setId(studentId);
        student.setFirstName("Jean");
        student.setLastName("Dupont");
        student.setEmail("jean.dupont@test.fr");

        StudentDTO studentDto = new StudentDTO();
        studentDto.setId(studentId);
        studentDto.setFirstName("Jean");
        studentDto.setLastName("Dupont");
        studentDto.setEmail("jean.dupont@test.fr");

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(studentDtoMapper.toDto(student)).thenReturn(studentDto);

        // WHEN
        StudentDTO result = studentService.findById(studentId);

        // THEN
        assertNotNull(result);
        assertEquals(studentId, result.getId());
        assertEquals("Jean", result.getFirstName());
        assertEquals("Dupont", result.getLastName());
        assertEquals("jean.dupont@test.fr", result.getEmail());

        verify(studentRepository).findById(studentId);
    }

    @Test
    void updateStudentSuccessful() {
        // GIVEN
        Long studentId = 1L;

        Student existingStudent = new Student();
        existingStudent.setId(studentId);
        existingStudent.setFirstName("Jean");
        existingStudent.setLastName("Dupont");
        existingStudent.setEmail("jean.dupont@test.fr");

        StudentDTO updateDto = new StudentDTO();
        updateDto.setFirstName("Jean");
        updateDto.setLastName("Martin");
        updateDto.setEmail("jean.martin@test.fr");

        Student updatedStudent = new Student();
        updatedStudent.setId(studentId);
        updatedStudent.setFirstName("Jean");
        updatedStudent.setLastName("Martin");
        updatedStudent.setEmail("jean.martin@test.fr");

        StudentDTO expectedDto = new StudentDTO();
        expectedDto.setId(studentId);
        expectedDto.setFirstName("Jean");
        expectedDto.setLastName("Martin");
        expectedDto.setEmail("jean.martin@test.fr");

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(existingStudent));
        doAnswer(invocation -> {
            StudentDTO dto = invocation.getArgument(0);
            Student entity = invocation.getArgument(1);
            entity.setFirstName(dto.getFirstName());
            entity.setLastName(dto.getLastName());
            entity.setEmail(dto.getEmail());
            return null;
        }).when(studentDtoMapper).updateEntityFromDto(updateDto, existingStudent);
        when(studentRepository.save(existingStudent)).thenReturn(updatedStudent);
        when(studentDtoMapper.toDto(updatedStudent)).thenReturn(expectedDto);

        // WHEN
        StudentDTO result = studentService.update(studentId, updateDto);

        // THEN
        assertNotNull(result);
        assertEquals(studentId, result.getId());
        assertEquals("Jean", result.getFirstName());
        assertEquals("Martin", result.getLastName());
        assertEquals("jean.martin@test.fr", result.getEmail());

        verify(studentRepository).findById(studentId);
        verify(studentDtoMapper).updateEntityFromDto(updateDto, existingStudent);
        verify(studentRepository).save(existingStudent);
    }

    @Test
    void deleteStudentSuccessful() {
        // GIVEN
        Long studentId = 1L;

        Student student = new Student();
        student.setId(studentId);
        student.setFirstName("Jean");
        student.setLastName("Dupont");
        student.setEmail("jean.dupont@test.fr");

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));

        // WHEN
        studentService.delete(studentId);

        // THEN
        verify(studentRepository).findById(studentId);
        verify(studentRepository).delete(student);
    }
}
