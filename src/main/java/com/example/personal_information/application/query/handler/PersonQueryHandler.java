package com.example.personal_information.application.query.handler;

import com.example.personal_information.application.port.input.query.PersonQueryUseCase;
import com.example.personal_information.application.port.output.PersonQueryRepository;
import com.example.personal_information.application.query.GetAllPersonQuery;
import com.example.personal_information.application.query.GetPersontByIdQuery;
import com.example.personal_information.domain.models.Person;

import java.util.List;

public class PersonQueryHandler implements PersonQueryUseCase {
    private final PersonQueryRepository repository;

    public PersonQueryHandler(PersonQueryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Person getPersonById(GetPersontByIdQuery query) {
        return repository.findById(query.id()).orElseThrow();
    }

    @Override
    public List<Person> getAllPersons(GetAllPersonQuery query) {
        return repository.findAll();
    }


}
