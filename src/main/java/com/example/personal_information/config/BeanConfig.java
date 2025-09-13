package com.example.personal_information.config;

import com.example.personal_information.application.command.handler.PersonCommandHandler;
import com.example.personal_information.application.port.input.command.PersonCommandUseCase;
import com.example.personal_information.application.port.input.query.PersonQueryUseCase;
import com.example.personal_information.application.port.output.PersonQueryRepository;
import com.example.personal_information.application.query.handler.PersonQueryHandler;
import com.example.personal_information.application.port.output.PersonCommandRepository;
import com.example.personal_information.domain.interfaces.PersonEmailService;
import com.example.personal_information.domain.service.PersonEmailServiceImpl;
import com.example.personal_information.infrastructure.repository.JpaPersonRepository;
import com.example.personal_information.infrastructure.repository.PersonQueryRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public PersonCommandUseCase personCommandUseCase(PersonCommandRepository personRepository, PersonEmailService personEmailService) {
        return new PersonCommandHandler(personRepository, personEmailService);
    }

    @Bean
    public PersonQueryUseCase personQueryUseCase(PersonQueryRepository personQueryRepository) {
        return new PersonQueryHandler(personQueryRepository);
    }

    @Bean
    public PersonEmailService personEmailService() {
        return new PersonEmailServiceImpl();
    }

    @Bean
    public PersonQueryRepository personQueryRepository(JpaPersonRepository jpaPersonRepository) {
        return new PersonQueryRepositoryAdapter(jpaPersonRepository);
    }
}
