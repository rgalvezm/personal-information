package com.example.personal_information.application.port.output;

import com.example.personal_information.domain.models.Person;

public interface PersonCommandRepository {
    Person save(Person person);
    Person update(Person person);
    void deleteById(Long id);
}
