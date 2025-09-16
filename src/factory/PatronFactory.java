package factory;

import entities.Patron;

import java.util.UUID;

public class PatronFactory {

    public static Patron createPatron(String name, String email, String phoneNumber) {
        String patronId = UUID.randomUUID().toString();
        return new Patron(patronId, name, email, phoneNumber);
    }
}
