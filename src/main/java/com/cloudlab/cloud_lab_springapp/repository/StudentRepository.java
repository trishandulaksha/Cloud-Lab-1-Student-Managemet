
package com.cloudlab.cloud_lab_springapp.repository;

import com.cloudlab.cloud_lab_springapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
