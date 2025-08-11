package se.Lexicon;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.Lexicon.Dao.TodoItemDAO;
import se.Lexicon.Dao.collection.TodoItemDAOCollection;
import se.Lexicon.Dao.sequencer.PersonIdSequencer;
import se.Lexicon.Dao.sequencer.TodoItemIdSequencer;
import se.Lexicon.model.Person;
import se.Lexicon.model.TodoItem;

import java.time.LocalDate;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class TodoItemDAOTest {


    private TodoItemDAO dao;

    @BeforeEach
    void setUp() {
        dao = new TodoItemDAOCollection();
        // reset sequencers for repeatable tests
        PersonIdSequencer.setCurrentId(0);
        TodoItemIdSequencer.setCurrentId(0);
    }

    @Test
    void persistAndFindAllAndFindById() {
        Person p = new Person(PersonIdSequencer.nextId(), "A", "B", "a@b.com");
        TodoItem t1 = new TodoItem(TodoItemIdSequencer.nextId(), "Shopping", "Buy milk", LocalDate.now().plusDays(1), p);
        dao.persist(t1);

        Collection<TodoItem> all = dao.findAll();
        assertEquals(1, all.size());
        assertEquals(t1, dao.findById(t1.getId()));
    }

    @Test
    void findAllByDoneStatusAndTitleContains() {
        Person p = new Person(PersonIdSequencer.nextId(), "A", "B", "a@b.com");
        TodoItem t1 = new TodoItem(TodoItemIdSequencer.nextId(), "Shopping", "desc", LocalDate.now().plusDays(1), p);
        TodoItem t2 = new TodoItem(TodoItemIdSequencer.nextId(), "Fix car", "desc", LocalDate.now().plusDays(1), p);
        t1.setDone(true);
        dao.persist(t1);
        dao.persist(t2);

        assertEquals(1, dao.findAllByDoneStatus(true).size());
        assertEquals(1, dao.findByTitleContains("fix").size());
    }

    @Test
    void findByPersonIdAndDeadlineBeforeAfter() {
        Person p1 = new Person(PersonIdSequencer.nextId(), "One", "Two", "one@example.com");
        Person p2 = new Person(PersonIdSequencer.nextId(), "Three", "Four", "three@example.com");

        TodoItem t1 = new TodoItem(TodoItemIdSequencer.nextId(), "T1", "d", LocalDate.now().minusDays(2), p1);
        TodoItem t2 = new TodoItem(TodoItemIdSequencer.nextId(), "T2", "d", LocalDate.now().plusDays(5), p2);

        dao.persist(t1);
        dao.persist(t2);

        assertEquals(1, dao.findByPersonId(p1.getId()).size());
        assertEquals(1, dao.findByDeadlineBefore(LocalDate.now()).size());
        assertEquals(1, dao.findByDeadlineAfter(LocalDate.now()).size());
    }

    @Test
    void removeById() {
        Person p = new Person(PersonIdSequencer.nextId(), "A", "B", "a@b.com");
        TodoItem t = new TodoItem(TodoItemIdSequencer.nextId(), "X", "d", LocalDate.now(), p);
        dao.persist(t);
        assertNotNull(dao.findById(t.getId()));

        dao.remove(t.getId());
        assertNull(dao.findById(t.getId()));
    }
}
