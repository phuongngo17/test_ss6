package org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.repository;

import org.example.hnk24cntt4_ngothihoaiphuong_kiemtrathuchanhsession06.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
