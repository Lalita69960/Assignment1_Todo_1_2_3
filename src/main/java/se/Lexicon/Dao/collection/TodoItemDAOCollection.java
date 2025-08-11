package se.Lexicon.Dao.collection;

import se.Lexicon.Dao.TodoItemDAO;
import se.Lexicon.model.TodoItem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;

public class TodoItemDAOCollection implements TodoItemDAO {

    private final Collection<TodoItem> items = new ArrayList<>();

    @Override
    public TodoItem persist(TodoItem todoItem) {
        items.add(todoItem);
        return todoItem;
    }

    @Override
    public TodoItem findById(int id) {
        return items.stream().filter(i -> i.getId() == id).findFirst().orElse(null);
    }

    @Override
    public Collection<TodoItem> findAll() {
        return new ArrayList<>(items);
    }

    @Override
    public Collection<TodoItem> findAllByDoneStatus(boolean done) {
        return items.stream().filter(i -> i.isDone() == done).collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByTitleContains(String title) {
        if (title == null) return new ArrayList<>();
        String lower = title.toLowerCase();
        return items.stream()
                .filter(i -> i.getTitle() != null && i.getTitle().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByPersonId(int personId) {
        return items.stream()
                .filter(i -> i.getCreator() != null && i.getCreator().getId() == personId)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByDeadlineBefore(LocalDate date) {
        return items.stream()
                .filter(i -> i.getDeadLine() != null && i.getDeadLine().isBefore(date))
                .collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByDeadlineAfter(LocalDate date) {
        return items.stream()
                .filter(i -> i.getDeadLine() != null && i.getDeadLine().isAfter(date))
                .collect(Collectors.toList());
    }

    @Override
    public void remove(int id) {
        items.removeIf(i -> i.getId() == id);
    }





}
