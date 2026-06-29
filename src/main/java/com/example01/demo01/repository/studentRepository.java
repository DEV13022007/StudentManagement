package com.example01.demo01.repository;

import com.example01.demo01.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository me ye batanan pdhta hai kaun se entity hai aur us ke andar jo id hai wo kaun type ke hai
@Repository
public interface studentRepository extends JpaRepository<Student,Long> {

}
