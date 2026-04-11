package com.peoplefirst.hrms.module.recruitment.dto;
import lombok.Data;

@Data
public class CandidateDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String resumeLink;
}