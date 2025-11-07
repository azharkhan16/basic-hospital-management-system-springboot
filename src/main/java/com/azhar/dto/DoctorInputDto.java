package com.azhar.dto;

import com.azhar.enums.DoctorCity;
import com.azhar.enums.DoctorSpeciality;
import lombok.Data;

@Data
public class DoctorInputDto {

    private String name;
    private DoctorCity city;
    private String email;
    private String phone;
    private DoctorSpeciality speciality;
}
