package com.azhar.service;

import com.azhar.dto.DoctorOutputDto;
import com.azhar.dto.PatientInputDto;
import com.azhar.dto.PatientOutputDto;

import java.util.List;

public interface PatientService {

    PatientOutputDto getPatient(Long id);
    List<PatientOutputDto> getAllPatients();
    PatientOutputDto addPatient(PatientInputDto patientInputDto);
    PatientOutputDto updatePatient(Long id, PatientInputDto patientInputDto);
    String removePatient(Long id);
    List<DoctorOutputDto> suggestDoctors(Long patientId);
}
