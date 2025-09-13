package com.example.personal_information.application.port.input.query;

import com.example.personal_information.application.query.GetAllPersonQuery;
import com.example.personal_information.application.query.GetPersontByIdQuery;
import com.example.personal_information.domain.models.Person;

import java.util.List;
import java.util.Optional;

public interface PersonQueryUseCase {
    Person getPersonById(GetPersontByIdQuery query);
    List<Person> getAllPersons(GetAllPersonQuery query);
}
