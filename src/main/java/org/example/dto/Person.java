package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class Person {

    private String fullname;
    private String document;
    private int age;
    private String sex;
    private String contactEmail;
    private String registrationDate;
    private String clinicalNotes;
    private FastaFile genome;



}
