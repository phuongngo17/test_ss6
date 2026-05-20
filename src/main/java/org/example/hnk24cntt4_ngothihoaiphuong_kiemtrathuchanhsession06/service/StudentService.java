package org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.service;


import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.model.entity.Student;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student createStudent(Student product);
    Student updateStudent(Long id, Student product);
    Student patchStudent(Long id, Map<String, Object> updates);
    void deleteStudent(Long id);
}
