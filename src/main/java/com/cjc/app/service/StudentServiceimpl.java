package com.cjc.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Student;
import com.cjc.app.repository.StudentRepository;

@Service
public class StudentServiceimpl implements StudentService {

	@Autowired
	private StudentRepository studentrepository;

	@Override
	public Student savestudent(Student student) {

		Student save = studentrepository.save(student);

		return save;
	}

	@Override
	public Student getsstudent(int id) {

		Optional<Student> option = studentrepository.findById(id);

		if (option.isPresent()) {
			Student student = option.get();
			return student;
		}
		return null;
	}

	@Override
	public String deletestudent(int id) {
		 boolean flag = studentrepository.existsById(id);
		 
		 if(flag)
		 {
			 studentrepository.deleteById(id);
			 
			 return "Record Delete Successfully";
		 }
		 
		return null;
	}

	@Override
	public List<Student> getallstudent() {
		
		List<Student> list = studentrepository.findAll();
		
		return list;
	}

	@Override
	public Student updatestudent(Student student, int id) {
		
		boolean flag = studentrepository.existsById(id);
		
		if(flag) {
			student.setRollno(id);
		 Student save = studentrepository.save(student);
		return save;
		}
		
		return null;
	}

	@Override
	public Student editstudent(Student student, int id) {
		
		if(studentrepository.existsById(id))
			
		{
			 Student student2 = studentrepository.findById(id).get();
			 
			 
			 if(student.getName()!=null)
			 {
				 student2.setName(student.getName());
			 }
			
			 if(student.getAddress()!=null)
			 {
				 student2.setAddress(student.getAddress());
			 }
			 
			 if(student.getRollno()!=0)
				 
			 {
				student2.setRollno(student.getRollno()); 
			 }
			 
			 if(student.getFees()!=0)
			 {
				 student2.setFees(student.getFees());
			 }
			 
			 Student save = studentrepository.save(student2);
			 
			 return save;
		}
		
		return null;
	}

	@Override
	public List<Student> sortbypage(int page, int size) {
		
		PageRequest pageRequest = PageRequest.of(page, size);
		Page<Student> all = studentrepository.findAll(pageRequest);
		
		List<Student> list = all.getContent();
		
		
		return list;
	}
	
	

}
