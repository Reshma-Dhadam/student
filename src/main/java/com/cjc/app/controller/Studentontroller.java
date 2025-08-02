package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Student;
import com.cjc.app.service.StudentService;

import net.bytebuddy.implementation.bytecode.constant.DefaultValue;

@RestController
public class Studentontroller {

	@Autowired
	private StudentService studentservice;

	@PostMapping(value = "/savestudent", consumes = { "application/xml" })
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
		Student students = studentservice.savestudent(student);

		return new ResponseEntity<Student>(students, HttpStatus.CREATED);
	}

	@GetMapping(value = "/getstudent/{id}", produces = { "application/xml" })
	public ResponseEntity<Student> getStudent(@PathVariable int id) {

		Student student = studentservice.getsstudent(id);

		if (student != null) {
			return new ResponseEntity<Student>(student, HttpStatus.OK);
		}

		return new ResponseEntity<Student>(student, HttpStatus.NO_CONTENT);

	}

	@DeleteMapping(value = "/deletestudent/{id}")
	public ResponseEntity<String> deletestudent(@PathVariable int id) {
		String msg = studentservice.deletestudent(id);

		if (msg != null) {
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}

		return new ResponseEntity<String>(msg, HttpStatus.NO_CONTENT);
	}

	@GetMapping(value = "/getallstudent")
	public List<Student> getallstudent() {

		List<Student> list = studentservice.getallstudent();
		return list;

	}

	@PutMapping(value = "/updatestudent/{id}", produces = { "application/xml" })
	public ResponseEntity<Student> updatestudent(@RequestBody Student student, @PathVariable int id) {
		Student students = studentservice.updatestudent(student, id);

		if (students != null) {
			return new ResponseEntity<Student>(students, HttpStatus.OK);
		}
		return new ResponseEntity<Student>(students, HttpStatus.NO_CONTENT);
	}
	
	@PatchMapping(value="/editstudent/{id}")
	public ResponseEntity<Student> editstudent(@RequestBody Student student ,@PathVariable int id )

	{
		Student students=studentservice.editstudent(student,id);
		
		if(students!=null)
		{
			return new ResponseEntity<Student>(students, HttpStatus.OK);
		}
		
		return new ResponseEntity<Student>(students, HttpStatus.NO_CONTENT);
	}
	
	@GetMapping(value="/sortbypage")
	public ResponseEntity<List<Student>> sortbypage(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "4") int size)
	{
		
		List<Student> student=studentservice.sortbypage(page,size);
		if(student!=null)
		{
			return new ResponseEntity<List<Student>>(student, HttpStatus.OK);
		}
		return new ResponseEntity<List<Student>>(student, HttpStatus.NO_CONTENT);
		
	}

}
