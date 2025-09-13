package com.example.personal_information.application.command.handler;

import com.example.personal_information.application.port.input.command.PersonCommandUseCase;
import com.example.personal_information.application.port.output.PersonCommandRepository;
import com.example.personal_information.application.command.CreatePersonCommand;
import com.example.personal_information.application.command.DeletePersonCommand;
import com.example.personal_information.application.command.UpdatePersonCommand;
import com.example.personal_information.domain.interfaces.PersonEmailService;
import com.example.personal_information.domain.models.Person;

public class PersonCommandHandler implements PersonCommandUseCase {
    private final PersonCommandRepository repository;
    private final PersonEmailService personEmailService;

    public PersonCommandHandler(PersonCommandRepository repository, PersonEmailService personEmailService) {
        this.repository = repository;
        this.personEmailService = personEmailService;
    }

    @Override
    public Person createPerson(CreatePersonCommand command) {
        if (!personEmailService.validateCorporateEmail(command.email())) throw new IllegalArgumentException("Invalid email");
        Person person = new Person(null, command.name(), command.email());
        return repository.save(person);
    }

    @Override
    public Person updatePerson(UpdatePersonCommand command) {
        if (!personEmailService.validateCorporateEmail(command.email())) throw new IllegalArgumentException("Invalid email");
        Person person = new Person(command.id(), command.name(), command.email());
        return repository.save(person);
    }

    @Override
    public void deletePerson(DeletePersonCommand command) {
        repository.deleteById(command.id());
    }
}
