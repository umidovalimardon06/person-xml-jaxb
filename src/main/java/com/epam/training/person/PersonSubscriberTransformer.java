package com.epam.training.person;

import com.epam.training.person.domain.Person;
import com.epam.training.person.domain.Phone;
import com.epam.training.person.domain.Subscriber;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PersonSubscriberTransformer implements Transformer<List<Person>, List<Subscriber>> {

    private final Predicate<Person> predicate;

    public PersonSubscriberTransformer(Predicate<Person> predicate) {
        this.predicate = predicate;
    }

    @Override
    public List<Subscriber> transform(List<Person> persons) {
        List<Subscriber> result = new ArrayList<>();

        for (Person p : persons) {
            if (!predicate.test(p)) continue;

            for (Phone phone : p.phones()) {
                String formatted = PhoneParser.format(phone);
                result.add(new Subscriber(formatted, p.name()));
            }
        }

        return result;
    }
}
