package se.Lexicon.Dao.collection;

import se.Lexicon.Dao.PersonDAO;
import se.Lexicon.model.Person;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

public class PersonDAOCollection implements PersonDAO {

    private final Collection<Person> persons = new ArrayList<>();

    @Override
    public Person persist(Person person) {
        persons.add(person);
        return person;
    }

    @Override
    public Person findById(int id) {
        Optional<Person> opt = persons.stream().filter(p -> p.getId() == id).findFirst();
        return opt.orElse(null);
    }

    @Override
    public Person findByEmail(String email) {
        Optional<Person> opt = persons.stream().filter(p -> p.getEmail().equals(email)).findFirst();
        return opt.orElse(null);
    }

    @Override
    public Collection<Person> findAll() {
        return new ArrayList<>(persons);
    }

    @Override
    public void remove(int id) {
        persons.removeIf(p -> p.getId() == id);
    }





}
