package se.Lexicon.dao;

import se.Lexicon.model.Person;

import java.util.Collection;

public interface People {
    Person create(Person person);
    Collection<Person> findAll();
    Person findById(int id);
    Collection<Person>findByName(String name);
    boolean deleteById(int id);
    Person update(Person person);


}
