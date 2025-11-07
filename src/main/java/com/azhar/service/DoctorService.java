package com.azhar.service;

import com.azhar.dto.DoctorInputDto;
import com.azhar.dto.DoctorOutputDto;

import java.util.List;

public interface DoctorService {

      DoctorOutputDto getDoctor(Long id);
      List<DoctorOutputDto> getAllDoctor();
      DoctorOutputDto addDoctor(DoctorInputDto  doctorInputDto);
      DoctorOutputDto updateDoctor(Long id , DoctorInputDto doctorInputDto);
      String removeDoctor(Long id);
}
