package com.epam.training.person.domain;

import java.time.LocalDate;
import java.util.UUID;

public record Person(UUID id, String name, LocalDate dateOfBirth) {
}
