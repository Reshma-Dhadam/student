package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Student;

public interface StudentService {

	Student savestudent(Student student);

	

	Student getsstudent(int id);



	String deletestudent(int id);



	List<Student> getallstudent();



	Student updatestudent(Student student, int id);



	Student editstudent(Student student, int id);



	List<Student> sortbypage(int page, int size);


}
