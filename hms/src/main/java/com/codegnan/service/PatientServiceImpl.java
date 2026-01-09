package com.codegnan.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codegnan.dto.PatientDto;
import com.codegnan.entity.Patient;
import com.codegnan.exceptions.InvalidPatientIdException;
import com.codegnan.mapper.PatientMapper;
import com.codegnan.repo.PatientRepo;
@Service
public class PatientServiceImpl implements PatientService{
private final PatientRepo patientRepo;
private final PatientMapper patientMapper;
private static final Logger log=LoggerFactory.getLogger(PatientServiceImpl.class);

	public PatientServiceImpl(PatientRepo patientRepo, PatientMapper patientMapper) {
	super();
	this.patientRepo = patientRepo;
	this.patientMapper = patientMapper;
}

	@Override
	@Transactional
	public PatientDto savePatient(PatientDto patientDto) {
	log.info("Registering new Patient");
	Patient patient =patientMapper.toEntity(patientDto);
	Patient saved=patientRepo.save(patient);
	log.debug("patient Registered with id {}",saved.getId());
	return patientMapper.toDto(saved);
	}

	@Override
	public PatientDto findPatientById(Integer id) {
		log.info("Fetching patient with Id {} ",id);
		Patient patient=patientRepo.findById(id)
				.orElseThrow(()->{
					log.warn("Patient Not Found with Id {}",id);
					return new InvalidPatientIdException("Patient id : "+id+"Not found");
				});
		return patientMapper.toDto(patient);
	}

	@Override
	public List<PatientDto> findAllPatients() {
		
		log.info("fetching all patients");
		List<PatientDto>list=patientRepo.findAll()
				.stream().map(patientMapper::toDto)
				.collect(Collectors.toList());
		log.debug("Total Patients found : {}",list.size());
		return list;
	}

	@Override
	public PatientDto updatePatient(PatientDto patientDto) {
		Integer id=patientDto.getPatientId();
		Patient existing=patientRepo.findById(id)
				.orElseThrow(()->{
					log.warn("Patient Not Found with Id {}",id);
					return new InvalidPatientIdException("Patient id : "+id+"Not found");
				});
		existing.setName(patientDto.getName());
		existing.setEmail(patientDto.getEmailAddress());
		existing.setMobile(patientDto.getPhone());
		existing.setGender(patientDto.getGender());
		existing.setAge(patientDto.getPatientAge());
		existing.setRegDate(patientDto.getRegistrationDateStr());
		Patient updated=patientRepo.save(existing);
		log.debug("patient Updated Successfully with Id {}",updated.getId());
		return patientMapper.toDto(updated);
	}

	@Override
	public PatientDto deletePatient(Integer id) {
		
		log.info("Deleting doctor with Id {} ",id);
		Patient patient=patientRepo.findById(id)
				.orElseThrow(()->{
					log.warn("doctor not found with id {} ",id);
					return new InvalidPatientIdException("patientId: "+id+"not found");
				});
		patientRepo.delete(patient);
		log.debug("Patient deleted with id {}",id);
		
		return patientMapper.toDto(patient);
	}

}