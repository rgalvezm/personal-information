package com.example.personal_information.domain.service;

import com.example.personal_information.domain.interfaces.PersonEmailService;

public class PersonEmailServiceImpl implements PersonEmailService {
    @Override
    public boolean validateCorporateEmail(String email) {
        return email.contains("@gmail.com");
    }
}
