package com.epam.training.person.domain;

import jakarta.xml.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "phonebook")
@XmlAccessorType(XmlAccessType.FIELD)
public class Phonebook {

    @XmlElement(name = "subscriber")
    private List<Subscriber> subscribers = new ArrayList<>();

    public Phonebook() { } // JAXB needs no-arg

    public Phonebook(List<Subscriber> subscribers) {
        this.subscribers = subscribers;
    }

    public List<Subscriber> getSubscribers() {
        return subscribers;
    }
}
