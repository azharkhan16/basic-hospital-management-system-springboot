package com.azhar.dto;

import com.azhar.entity.Bill;
import com.azhar.enums.PatientSymptom;
import lombok.Data;

@Data
public class PatientOutputDto {

    private Long id;
    private String name;
    private String city;
    private String email;
    private String phone;
    private PatientSymptom symptom;
    private Bill bill;

}
