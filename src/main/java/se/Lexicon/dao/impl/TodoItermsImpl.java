package se.Lexicon.dao.impl;

import se.Lexicon.dao.TodoItems;
import se.Lexicon.db.MySQLDatabaseConnection;
import se.Lexicon.model.Person;
import se.Lexicon.model.Todo;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TodoItermsImpl implements TodoItems {
    private final Connection connection;

    public TodoItermsImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Todo create(Todo todo) {
        String sql = "INSERT INTO todo_item (title, description, deadline, done, assignee_id) VALUES (?, ?, ?, ?, ?)";
        try (//Connection connection = MySQLDatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, todo.getTitle());
            stmt.setString(2, todo.getDescription());
            stmt.setDate(3, Date.valueOf(todo.getDeadLine()));
            stmt.setBoolean(4, todo.isDone());
            if (todo.getAssigneeId() > 0) {
                stmt.setInt(5, todo.getAssigneeId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                todo.setId(rs.getInt(1));
            }
            return todo;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public Collection<Todo> findAll() {
        Collection<Todo> todos = new ArrayList<>();
        String sql = "SELECT * FROM todo_item";
        try (
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Todo todo=new Todo(rs.getInt("todo_id"),
                                   rs.getString("title"),
                        rs.getString("description"),
                        rs.getDate("deadline").toLocalDate(),
                        rs.getBoolean("done"),
                        rs.getInt("assignee_id")
            );
                todos.add(todo);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return todos;

    }

    @Override
    public Todo findById(int id) {
        String sql = "SELECT * FROM todo_item WHERE todo_id=?";
        try (
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Todo(
                        rs.getInt("todo_id"),                  // id
                        rs.getString("title"),                 // title
                        rs.getString("description"),           // description
                        rs.getDate("deadline").toLocalDate(),  // deadline (converted to LocalDate)
                        rs.getBoolean("done"),                 // done
                        rs.getInt("assignee_id")



                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public Collection<Todo> findByDoneStatus(boolean done) {
        Collection<Todo> todos = new ArrayList<>();
        String sql = "SELECT * FROM todo_item WHERE done=?";
        try (//Connection conn = MySQLDatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, done);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                todos.add(new Todo(
                        rs.getInt("todo_id"),                  // id
                        rs.getString("title"),                 // title
                        rs.getString("description"),           // description
                        rs.getDate("deadline").toLocalDate(),  // deadline (converted to LocalDate)
                        rs.getBoolean("done"),                 // done
                        rs.getInt("assignee_id")
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return todos;
    }

    @Override
    public Collection<Todo> findByAssignee(int id) {
        Collection<Todo> todos = new ArrayList<>();
        String sql = "SELECT * FROM todo_item WHERE assignee_id=?";
        try (Connection connection = MySQLDatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                todos.add(new Todo(rs.getInt("todo_id"),                  // id
                        rs.getString("title"),                 // title
                        rs.getString("description"),           // description
                        rs.getDate("deadline").toLocalDate(),  // deadline (converted to LocalDate)
                        rs.getBoolean("done"),                 // done
                        rs.getInt("assignee_id")
                        )
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return todos;


    }



    @Override
    public Collection<Todo> findByUnassignedTodoItems() {

        Collection<Todo> todos = new ArrayList<>();
        String sql = "SELECT * FROM todo_item WHERE assignee_id IS NULL";
        try (Connection conn = MySQLDatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                todos.add(new Todo(rs.getInt("todo_id"),                  // id
                        rs.getString("title"),                 // title
                        rs.getString("description"),           // description
                        rs.getDate("deadline").toLocalDate(),  // deadline (converted to LocalDate)
                        rs.getBoolean("done"),                 // done
                        rs.getInt("assignee_id")

                        )

                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return todos;




    }

    @Override
    public Todo update(Todo todo) {
        String sql = "UPDATE todo_item SET title=?, description=?, deadline=?, done=?, assignee_id=? WHERE todo_id=?";
        try (//Connection conn = MySQLDatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, todo.getTitle());
            stmt.setString(2, todo.getDescription());
            stmt.setDate(3, Date.valueOf(todo.getDeadLine()));
            stmt.setBoolean(4, todo.isDone());

            if (todo.getId() > 0) {
                stmt.setInt(5, todo.getAssigneeId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }

            stmt.setInt(6, todo.getId());
            stmt.executeUpdate();

            return todo;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public boolean deleteById(int id) {

        String sql = "DELETE FROM todo_item WHERE todo_id=?";
        try (Connection conn = MySQLDatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public Collection<Todo> findByAssignee(Person person) {

        Collection<Todo> todos = new ArrayList<>();
        String sql = "SELECT t.* FROM todo_item t " +
                "JOIN person p ON t.assignee_id = p.person_id " +
                "WHERE p.person_id = ? OR (p.first_name = ? AND p.last_name = ?)";

        try (//Connection connection = MySQLDatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, person.getId());
            stmt.setString(2, person.getFirstName());
            stmt.setString(3, person.getLastName());

            ResultSet rs = stmt.executeQuery();
            boolean found = false;
            while (rs.next()) {
                todos.add(new Todo(
                        rs.getInt("todo_id"),                  // id
                        rs.getString("title"),                 // title
                        rs.getString("description"),           // description
                        rs.getDate("deadline").toLocalDate(),  // deadline
                        rs.getBoolean("done"),                 // done
                        rs.getInt("assignee_id")               // assigneeId
                ));
            }
            if (todos.isEmpty()) {
                System.out.println("⚠ No todos found for: "
                        + person.getFirstName() + " " + person.getLastName());
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return todos;



       // return List.of();
    }
}
