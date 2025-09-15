package se.Lexicon.dao.impl;

import se.Lexicon.dao.People;
import se.Lexicon.db.MySQLDatabaseConnection;
import se.Lexicon.model.Person;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PeopleImpl implements People {
    private final Connection connection;

    public PeopleImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Person create(Person person) {
        String sql = "INSERT INTO person(first_name, last_name) VALUES(?, ?)";
        try (//Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, person.getFirstName());
            stmt.setString(2, person.getLastName());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                person.setId(rs.getInt(1));
            }
            return person;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }





    }

    @Override
    public Collection<Person> findAll() {
        Collection<Person> people = new ArrayList<>();
        String sql = "SELECT * FROM person";
        try (//Connection connection = MySQLDatabaseConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                people.add(new Person(rs.getInt("person_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return people;


    }

    @Override
    public Person findById(int id) {
        String sql = "SELECT * FROM person WHERE person_id=?";
        try (
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Person(rs.getInt("person_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return null;
    }

    @Override
    public Collection<Person> findByName(String name) {
        Collection<Person> people = new ArrayList<>();
        String sql = "SELECT * FROM person WHERE first_name LIKE ? OR last_name LIKE ?";
        try (
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            stmt.setString(2, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                people.add(new Person(rs.getInt("person_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return people;
    }

    @Override
    public Person update(Person person) {
        String sql = "UPDATE person SET first_name=?, last_name=? WHERE person_id=?";
        try (
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, person.getFirstName());
            stmt.setString(2, person.getLastName());
            stmt.setInt(3, person.getId());
            stmt.executeUpdate();
            return person;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM person WHERE person_id=?";
        try (
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
