package com.aslam.repo;

import java.util.List;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;

import com.aslam.entity.Student;

public interface StudentsRepo extends JpaRepositoryImplementation<Student, Integer>{

	

}
