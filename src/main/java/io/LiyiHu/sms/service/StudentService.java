package io.LiyiHu.sms.service;

import io.LiyiHu.sms.dto.StudentDto;

import java.util.List;

public interface StudentService {
    StudentDto createStudent (StudentDto studentDto);

    StudentDto getStudentById (Long id);

    List<StudentDto> getAllStudents();

    StudentDto updateStudent(Long studentId, StudentDto updatedStudent);

    void deleteStudent(Long studentId);
}
