package com.example.personal_information.infrastructure.repository;

import com.example.personal_information.application.port.output.PersonCommandRepository;
import com.example.personal_information.domain.models.Person;
import com.example.personal_information.infrastructure.mapper.PersonMapper;
import org.springframework.stereotype.Repository;

@Repository
public class PersonCommandRepositoryAdapter implements PersonCommandRepository {

    private final JpaPersonRepository jpaPersonRepository;

    public PersonCommandRepositoryAdapter(JpaPersonRepository jpaPersonRepository){
        this.jpaPersonRepository = jpaPersonRepository;
    }

    @Override
    public Person save(Person person) {
        return PersonMapper.toDomain(jpaPersonRepository.save(PersonMapper.toEntity(person)));
    }

    @Override
    public Person update(Person person) {
        return PersonMapper.toDomain(jpaPersonRepository.save(PersonMapper.toEntity(person)));
    }


    @Override
    public void deleteById(Long id) {
        jpaPersonRepository.deleteById(id);
    }
}
