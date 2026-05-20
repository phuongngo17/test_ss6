package org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.model.entity.Student;
import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.repository.StudentRepository;
import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy sinh viên với id: " + id
                        ));
    }

    @Override
    public Student createStudent(Student student) {

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student oldStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy sinh viên với id: " + id
                        ));

        oldStudent.setFullName(student.getFullName());
        oldStudent.setEmail(student.getEmail());
        oldStudent.setGpa(student.getGpa());

        return studentRepository.save(oldStudent);
    }

    @Override
    public Student patchStudent(Long id, Map<String, Object> updates) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy sinh viên với id: " + id
                        ));

        if (updates.containsKey("fullName")) {
            student.setFullName(
                    updates.get("fullName").toString()
            );
        }

        if (updates.containsKey("email")) {
            student.setEmail(
                    updates.get("email").toString()
            );
        }

        if(updates.containsKey("gpa")) {
            student.setGpa(
                    Double.parseDouble(updates.get("gpa").toString())
            );
        }

        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy sinh viên với id: " + id
                        ));

        studentRepository.delete(student);
    }
}