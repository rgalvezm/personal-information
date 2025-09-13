package com.example.personal_information.application.port.output;

import com.example.personal_information.domain.models.Person;

import java.util.List;
import java.util.Optional;

public interface PersonQueryRepository {
    Optional<Person> findById(Long id);
    List<Person> findAll();
}
