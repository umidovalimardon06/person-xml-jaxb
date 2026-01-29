package com.epam.training.person.persistence;

import com.epam.training.person.domain.Phonebook;
import com.epam.training.person.domain.Subscriber;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.OutputStream;
import java.util.List;

public class XMLSubscriberWriter implements DataWriter<List<Subscriber>> {

    private final OutputStream out;

    public XMLSubscriberWriter(OutputStream out) {
        this.out = out;
    }

    @Override
    public void write(List<Subscriber> value) {
        try {
            JAXBContext ctx = JAXBContext.newInstance(Phonebook.class);
            Marshaller marshaller = ctx.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(new Phonebook(value), out);
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() {
        try {
            out.close();
        } catch (Exception ignored) {}
    }
}
