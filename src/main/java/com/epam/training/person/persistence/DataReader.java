package com.epam.training.person.persistence;

import com.epam.training.person.domain.Person;

import java.util.List;

public interface DataReader<T> extends AutoCloseable{
    List<Person> read();
}
