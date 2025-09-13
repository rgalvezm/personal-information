package com.example.personal_information.presentation.controller;

import com.example.personal_information.application.command.CreatePersonCommand;
import com.example.personal_information.application.command.DeletePersonCommand;
import com.example.personal_information.application.command.UpdatePersonCommand;
import com.example.personal_information.application.port.input.command.PersonCommandUseCase;
import com.example.personal_information.application.port.input.query.PersonQueryUseCase;
import com.example.personal_information.application.query.GetAllPersonQuery;
import com.example.personal_information.application.query.GetPersontByIdQuery;
import com.example.personal_information.domain.models.Person;
import com.example.personal_information.presentation.dto.PersonRequest;
import com.example.personal_information.presentation.dto.PersonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final PersonCommandUseCase personCommandUseCase;
    private final PersonQueryUseCase personQueryUseCase;

    public PersonController(PersonCommandUseCase personCommandUseCase, PersonQueryUseCase personQueryUseCase) {
        this.personCommandUseCase = personCommandUseCase;
        this.personQueryUseCase = personQueryUseCase;
    }

    @PostMapping
    public ResponseEntity<PersonResponse> createPerson(@RequestBody PersonRequest request) {
        Person person = personCommandUseCase.createPerson(new CreatePersonCommand(request.name(), request.email()));
        return new ResponseEntity<>(PersonResponse.fromDomain(person), HttpStatus.CREATED);
    }

    @GetMapping
    public List<PersonResponse> getAllPerson() {
        return personQueryUseCase.getAllPersons(new GetAllPersonQuery()).stream().map(PersonResponse::fromDomain).toList();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonResponse> updatePerson(@RequestBody PersonRequest request, @PathVariable Long id) {
        Person person = personCommandUseCase.updatePerson(new UpdatePersonCommand(id, request.name(), request.email()));
        return new ResponseEntity<>(PersonResponse.fromDomain(person), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponse> getPersonById(@PathVariable Long id) {
        Person person =  personQueryUseCase.getPersonById(new GetPersontByIdQuery(id));
        return new ResponseEntity<>(PersonResponse.fromDomain(person), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        personCommandUseCase.deletePerson(new DeletePersonCommand(id));
        return ResponseEntity.noContent().build();
    }
}
