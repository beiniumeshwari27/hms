package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.PatientDto;
import com.codegnan.dto.VisitDto;
import com.codegnan.exceptions.InvalidPatientIdException;
import com.codegnan.service.PatientService;
import com.codegnan.service.VisitService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/patients")
@CrossOrigin
public class PatientController {
private static final Logger log=LoggerFactory.getLogger(PatientController.class);
private final PatientService patientService;
private final VisitService visitservice;
public PatientController(PatientService patientService, VisitService visitservice) {
	super();
	this.patientService = patientService;
	this.visitservice = visitservice;
}
@GetMapping
public List<PatientDto> getAllPatients(){
	log.info("GET/patients");
	return patientService.findAllPatients();
	}
@GetMapping("/{id}")
public PatientDto getPatientById(@PathVariable Integer id) {
	log.info("GET/patients/{}",id);
	return patientService.findPatientById(id);
}
@PostMapping
public ResponseEntity<PatientDto> createPatient(
		@Valid @RequestBody PatientDto patientDto){
	log.info("POST/patients");
	PatientDto saved=patientService.savePatient(patientDto);
	log.debug("Patient craeted with ID {} ",saved.getPatientId());
	return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}
@PutMapping("/{id}")
public PatientDto updatePatient(
		@PathVariable Integer id,
		@Valid @RequestBody PatientDto patientDto) {
	log.info("PUT/patients/{} ",id);
	if(patientDto.getPatientId()==null||!id.equals(patientDto.getPatientId())) {
		log.warn("patient Id Mismatch : path ={} , body={} ",id,patientDto.getPatientId());
		throw new InvalidPatientIdException("Patient Id in path and Body must match");
	}
	return patientService.updatePatient(patientDto);
}
@DeleteMapping("/{id}")
public PatientDto deletePatient(@PathVariable Integer id) {
	log.info("DELETE /patients/{}", id);
	return patientService.deletePatient(id);
}
@GetMapping("/{id}/visits")
public List<VisitDto> getVisitsByPatient(@PathVariable Integer id) {
	log.info("GET /patients/{}/visits", id);
	return visitservice.findVisitsByPatientId(id);
}
}