package com.epam.training.person;

import com.epam.training.person.domain.Person;
import com.epam.training.person.domain.Subscriber;
import com.epam.training.person.persistence.CSVPersonReader;
import com.epam.training.person.persistence.DataReader;
import com.epam.training.person.persistence.DataWriter;
import com.epam.training.person.persistence.XMLSubscriberWriter;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class Application {

    private static final Path INPUT_CSV = Path.of("data", "person.csv");
    private static final Path OUTPUT_XML = Path.of("data", "phonebook.xml");
    private static final LocalDate DATE_LIMIT = LocalDate.of(1990, 1, 1);

    public static void main(String[] args) {
        new Application().run();
    }

    private void run() {
        List<Person> persons = readPersons(INPUT_CSV);

        List<Subscriber> subscribers = new PersonSubscriberTransformer(
                new PersonDateOfBirthPredicate(DATE_LIMIT)
        ).transform(persons);

        writeSubscribers(OUTPUT_XML, subscribers);
    }

    private List<Person> readPersons(Path path) {
        if (!Files.exists(path)) {
            throw new IllegalStateException("Input CSV not found: " + path.toAbsolutePath());
        }

        try (InputStream in = Files.newInputStream(path);
             CSVPersonReader reader = new CSVPersonReader(in)) {

            return reader.read();

        } catch (Exception e) {
            throw new RuntimeException("Failed to read persons from: " + path.toAbsolutePath(), e);
        }
    }

    private void writeSubscribers(Path path, List<Subscriber> subscribers) {
        try {
            Files.createDirectories(path.getParent());
        } catch (Exception e) {
            throw new RuntimeException("Failed to create output directory: " + path.getParent().toAbsolutePath(), e);
        }

        try (OutputStream out = Files.newOutputStream(path);
             DataWriter<List<Subscriber>> writer = new XMLSubscriberWriter(out)) {

            writer.write(subscribers);

        } catch (Exception e) {
            throw new RuntimeException("Failed to write phonebook XML to: " + path.toAbsolutePath(), e);
        }
    }
}
