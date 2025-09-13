package com.example.personal_information.presentation.dto;

import com.example.personal_information.domain.models.Person;

public record PersonResponse(Long id, String name, String email) {
    public static PersonResponse fromDomain(Person person) {
        return new PersonResponse(person.getId(), person.getName(), person.getEmail());
    }
}