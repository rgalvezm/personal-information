package com.example.personal_information.application.port.input.command;

import com.example.personal_information.application.command.CreatePersonCommand;
import com.example.personal_information.application.command.DeletePersonCommand;
import com.example.personal_information.application.command.UpdatePersonCommand;
import com.example.personal_information.domain.models.Person;

public interface PersonCommandUseCase {
    Person createPerson(CreatePersonCommand command);
    Person updatePerson(UpdatePersonCommand command);
    void deletePerson(DeletePersonCommand command);
}
