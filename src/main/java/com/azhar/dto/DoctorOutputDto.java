package com.azhar.dto;

import com.azhar.enums.DoctorCity;
import com.azhar.enums.DoctorSpeciality;
import lombok.Data;

@Data
public class DoctorOutputDto {

    private Long id;
    private String name;
    private DoctorCity city;
    private String email;
    private String phone;
    private DoctorSpeciality speciality;
}
