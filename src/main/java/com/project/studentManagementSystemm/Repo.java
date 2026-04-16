package com.project.studentManagementSystemm;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Repo extends JpaRepository<Student,Integer> {
   List<Student>findByNameContaining(String name);


}

