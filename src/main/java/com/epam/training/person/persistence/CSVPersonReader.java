package com.epam.training.person.persistence;

import com.epam.training.person.PhoneParser;
import com.epam.training.person.domain.Gender;
import com.epam.training.person.domain.Location;
import com.epam.training.person.domain.Person;
import com.epam.training.person.domain.Phone;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class CSVPersonReader implements DataReader<Person>{

    private final Scanner scanner;

    public CSVPersonReader(InputStream in) {
        this.scanner = new Scanner(in);
    }

    @Override
    public List<Person> read() {
        List<Person> persons = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] v = line.split(",");

            UUID id = UUID.fromString(v[0]);
            String name = v[1];
            LocalDate dob = LocalDate.parse(v[2]);

            Location placeOfBirth = new Location(
                    v[3], // iso3166
                    v[4], // country
                    v[5], // zip
                    v[6]  // city
            );

            Gender gender = Gender.valueOf(v[7].toUpperCase());

            List<Phone> phones = new ArrayList<>();
            for (int i = 8; i < v.length; i++) {
                if (!v[i].equals("-")) {
                    phones.add(PhoneParser.parse(v[i]));
                }
            }

            persons.add(new Person(id, name, dob, placeOfBirth, gender, phones));
        }

        return persons;
    }

    @Override
    public void close() throws Exception {

    }
}
