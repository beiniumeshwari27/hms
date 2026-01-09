package com.codegnan.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
public class Doctor extends Person{
private String specialization;
private Integer experience;
private String degrees;
private Double salary;
@OneToMany(mappedBy="doctor",cascade=CascadeType.ALL)
private List<Visit>visits;
public Doctor(String specialization, Integer experience, String degrees, Double salary) {
	super();
	this.specialization = specialization;
	this.experience = experience;
	this.degrees = degrees;
	this.salary = salary;
}

public Doctor() {
	super();
	// TODO Auto-generated constructor stub
}

public Doctor(Integer id, String name, String email, String mobile, String gender) {
	super(id, name, email, mobile, gender);
	// TODO Auto-generated constructor stub
}

public Doctor(String name, String email, String mobile, String gender) {
	super(name, email, mobile, gender);
	// TODO Auto-generated constructor stub
}

public String getSpecialization() {
	return specialization;
}
public void setSpecialization(String specialization) {
	this.specialization = specialization;
}
public Integer getExperience() {
	return experience;
}
public void setExperience(Integer experience) {
	this.experience = experience;
}
public String getDegrees() {
	return degrees;
}
public void setDegrees(String degrees) {
	this.degrees = degrees;
}
public Double getSalary() {
	return salary;
}
public void setSalary(Double salary) {
	this.salary = salary;
}
public List<Visit> getVisits() {
	return visits;
}
public void setVisits(List<Visit> visits) {
	this.visits = visits;
}
@Override
public String toString() {
	return "Doctor [" + super.toString() + ", specialization + "+specialization+" experience=" + experience + ", degrees=" + degrees
			+ ", salary=" + salary + "]";
}

}