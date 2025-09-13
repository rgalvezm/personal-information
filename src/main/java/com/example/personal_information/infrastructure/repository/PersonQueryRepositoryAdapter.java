package com.example.personal_information.infrastructure.repository;

import com.example.personal_information.application.port.output.PersonQueryRepository;
import com.example.personal_information.domain.models.Person;
import com.example.personal_information.infrastructure.mapper.PersonMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PersonQueryRepositoryAdapter implements PersonQueryRepository {

    private final JpaPersonRepository jpaPersonRepository;

    public PersonQueryRepositoryAdapter(JpaPersonRepository jpaPersonRepository){
        this.jpaPersonRepository = jpaPersonRepository;
    }
    @Override
    public Optional<Person> findById(Long id) {
        return jpaPersonRepository.findById(id).map(PersonMapper::toDomain);
    }

    @Override
    public List<Person> findAll() {
        return jpaPersonRepository.findAll().stream().map(PersonMapper::toDomain).collect(Collectors.toList());
    }
}
