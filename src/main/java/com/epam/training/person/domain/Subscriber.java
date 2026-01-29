package com.epam.training.person.domain;

import jakarta.xml.bind.annotation.*;

import java.util.Objects;

@XmlAccessorType(XmlAccessType.FIELD)
public class Subscriber {

    @XmlElement(name = "phone-number")
    private String phone;

    @XmlElement(name = "client-name")
    private String clientName;

    public Subscriber() { } // JAXB needs no-arg

    public Subscriber(String phone, String clientName) {
        this.phone = phone;
        this.clientName = clientName;
    }

    public String getPhone() {
        return phone;
    }

    public String getClientName() {
        return clientName;
    }

    // Needed for your previous list equality tests
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Subscriber that)) return false;
        return Objects.equals(phone, that.phone) &&
                Objects.equals(clientName, that.clientName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone, clientName);
    }
}
