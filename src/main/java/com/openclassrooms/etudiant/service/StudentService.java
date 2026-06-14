package com.openclassrooms.etudiant.service;

import com.openclassrooms.etudiant.dto.StudentDTO;
import com.openclassrooms.etudiant.entities.Student;
import com.openclassrooms.etudiant.mapper.StudentDtoMapper;
import com.openclassrooms.etudiant.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentDtoMapper studentDtoMapper;

    public StudentDTO create(StudentDTO studentDTO) {
        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new IllegalArgumentException("Student with email " + studentDTO.getEmail() + " already exists");
        }

        Student student = studentDtoMapper.toEntity(studentDTO);
        Student savedStudent = studentRepository.save(student);
        return studentDtoMapper.toDto(savedStudent);
    }

    public List<StudentDTO> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(studentDtoMapper::toDto)
                .toList();
    }

    public StudentDTO findById(Long id) {
        Student student = getStudentById(id);
        return studentDtoMapper.toDto(student);
    }

    public StudentDTO update(Long id, StudentDTO studentDTO) {
        Student student = getStudentById(id);

        studentDtoMapper.updateEntityFromDto(studentDTO, student);

        Student updatedStudent = studentRepository.save(student);
        return studentDtoMapper.toDto(updatedStudent);
    }

    public void delete(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    private Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student with id " + id + " not found"));
    }
}
