package org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.controller;

import lombok.RequiredArgsConstructor;
import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.model.dto.response.ApiDataResponse;
import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.model.entity.Student;
import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Student>>> getAllStudents() {

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sinh viên thành công",
                studentService.getAllStudents(),
                HttpStatus.OK
        ), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> getStudentsById(
            @PathVariable Long id
    ) {

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy sinh viên theo id thành công",
                studentService.getStudentById(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Student>> createStudent(
            @RequestBody Student student
    ) {

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm sinh viên " + student.getFullName() + " thành công",
                studentService.createStudent(student),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sinh viên thành công",
                studentService.updateStudent(id, student),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> patchStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật một phần sinh viên thành công",
                studentService.patchStudent(id, updates),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<String>> deleteStudent(
            @PathVariable Long id
    ) {

        studentService.deleteStudent(id);

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xóa sinh viên thành công",
                null,
                HttpStatus.NO_CONTENT
        ), HttpStatus.NO_CONTENT);
    }
}