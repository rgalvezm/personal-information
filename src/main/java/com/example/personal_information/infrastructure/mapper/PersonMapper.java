package com.example.personal_information.infrastructure.mapper;

import com.example.personal_information.domain.models.Person;
import com.example.personal_information.infrastructure.entity.PersonEntity;

public class PersonMapper {
    public static Person toDomain(PersonEntity entity) {
        return new Person(entity.getId(), entity.getName(), entity.getEmail());
    }

    public static PersonEntity toEntity(Person domain) {
        PersonEntity entity = new PersonEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setEmail(domain.getEmail());
        return entity;
    }
}
