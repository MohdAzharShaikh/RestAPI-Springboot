package com.example.RestApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//DTOs are used for communication mainly between:
//Controller ⇄ Service layer
//Why?
//Because:
//Controller interacts with the outside world (API / UI)
//Service layer contains business logic
//DTO helps protect your entity from outsiders
//DTO ensures controlled input + clean output
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {

    private long id;
    private String name;
    private String email;
}
