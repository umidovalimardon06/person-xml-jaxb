package com.epam.training.person;

import com.epam.training.person.domain.Phone;

public final class PhoneParser {

    private PhoneParser() {}

    public static Phone parse(String value) {
        if (value == null) throw new IllegalArgumentException("Phone is null");
        String v = value.trim();

        // ##########
        if (v.matches("\\d{10}")) {
            return new Phone(v.substring(0, 3), v.substring(3, 6), v.substring(6, 10));
        }

        // ###-###-####
        if (v.matches("\\d{3}-\\d{3}-\\d{4}")) {
            String[] parts = v.split("-");
            return new Phone(parts[0], parts[1], parts[2]);
        }

        throw new IllegalArgumentException("Invalid phone format: " + value);
    }

    public static String format(Phone phone) {
        return phone.area() + "-" + phone.region() + "-" + phone.local();
    }
}
