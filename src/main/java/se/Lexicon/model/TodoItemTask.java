package se.Lexicon.model;

import java.util.Objects;

public class TodoItemTask {

    private int id;
    private boolean assigned;
    private TodoItem todoItem;
    private Person assignee;

    public TodoItemTask(int id, TodoItem todoItem, Person assignee) {
        if (todoItem == null) throw new IllegalArgumentException("todoItem required");
        if (assignee == null) throw new IllegalArgumentException("assignee required");
        this.id = id;
        this.todoItem = todoItem;
        this.assignee = assignee;
        this.assigned = true;
    }

    public int getId() { return id; }

    public boolean isAssigned() { return assigned; }
    public void setAssigned(boolean assigned) { this.assigned = assigned; }

    public TodoItem getTodoItem() { return todoItem; }
    public void setTodoItem(TodoItem todoItem) {
        if (todoItem == null) throw new IllegalArgumentException("todoItem required");
        this.todoItem = todoItem;
    }

    public Person getAssignee() { return assignee; }
    public void setAssignee(Person assignee) {
        if (assignee == null) throw new IllegalArgumentException("assignee required");
        this.assignee = assignee;
    }

    // toString: all fields except Person object(s) -> exclude assignee, but include todoItem
    @Override
    public String toString() {
        return "id: " + id + ", assigned: " + assigned + ", todoItem: [" + todoItem.toString() + "]";
    }

    // equals & hashCode: include all fields except Person objects (exclude assignee)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TodoItemTask)) return false;
        TodoItemTask that = (TodoItemTask) o;
        return id == that.id &&
                assigned == that.assigned &&
                Objects.equals(todoItem, that.todoItem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, assigned, todoItem);
    }
}
