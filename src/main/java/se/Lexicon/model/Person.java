package se.Lexicon.model;

import java.util.Objects;

public class Person {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private AppUser credentials; // can be null

    public Person(int id, String firstName, String lastName, String email) {
        if (firstName == null) throw new IllegalArgumentException("firstName cannot be null");
        if (lastName == null) throw new IllegalArgumentException("lastName cannot be null");
        if (email == null) throw new IllegalArgumentException("email cannot be null");
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId() { return id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null) throw new IllegalArgumentException("firstName cannot be null");
        this.firstName = firstName;
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null) throw new IllegalArgumentException("lastName cannot be null");
        this.lastName = lastName;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null) throw new IllegalArgumentException("email cannot be null");
        this.email = email;
    }

    public AppUser getCredentials() { return credentials; }
    public void setCredentials(AppUser credentials) { this.credentials = credentials; }

    // toString replaces getSummary and should NOT print credentials
    @Override
    public String toString() {
        return "id: " + id + ", name: " + firstName + " " + lastName + ", email: " + email;
    }

    // equals & hashCode: exclude credentials per requirement
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id == person.id &&
                Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(email, person.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, email);
    }

}
