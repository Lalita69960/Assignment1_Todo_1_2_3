package se.Lexicon;


import se.Lexicon.Dao.collection.TodoItemDAOCollection;
import se.Lexicon.Dao.sequencer.PersonIdSequencer;
import se.Lexicon.Dao.sequencer.TodoItemIdSequencer;
import se.Lexicon.model.Person;
import se.Lexicon.model.TodoItem;
import se.Lexicon.Dao.TodoItemDAO;

import java.time.LocalDate;

public class Main {
// (for  running purpose only)
    public static void main(String[] args) {


        TodoItemDAO todoDao = new TodoItemDAOCollection();

        Person p = new Person(PersonIdSequencer.nextId(), "Marcus", "adson", "t@u.com");

        TodoItem item = new TodoItem(TodoItemIdSequencer.nextId(), "Change tyre", "Change the red-BMW car's front_left tyre. ", LocalDate.now().plusDays(3), p);
        TodoItem item1 = new TodoItem(TodoItemIdSequencer.nextId(), "Change colour", "Change the Volvo car's colour. ", LocalDate.now().plusDays(3), p);
        todoDao.persist(item);
        todoDao.persist(item1);

        System.out.println("All todo items:");
        todoDao.findAll().forEach(System.out::println);

    }


    }

