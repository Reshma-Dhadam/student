package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
@XmlRootElement
@Entity
@Table(name = "Student_dtl")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Student_id")
	private int rollno;

	@Column(name = "Student_Name")
	private String name;

	@Column(name = "Student_Address")
	private String address;

	@Column(name = "Student_Fees")
	private double fees;

	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int rollno, String name, String address, double fees) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.address = address;
		this.fees = fees;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

}
