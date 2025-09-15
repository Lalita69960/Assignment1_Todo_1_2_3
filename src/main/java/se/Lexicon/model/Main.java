package se.Lexicon.model;

import se.Lexicon.dao.People;
import se.Lexicon.dao.TodoItems;
import se.Lexicon.dao.impl.PeopleImpl;
import se.Lexicon.dao.impl.TodoItermsImpl;
import se.Lexicon.db.MySQLDatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
       try(Connection connection = MySQLDatabaseConnection.getConnection();) {


           People people = new PeopleImpl(connection);
           //people.findAll().forEach(System.out::println);
                      //---for saving person in DB---
           //people.create(new Person("ranu","Shahi"));
         //  people.findAll().forEach(System.out::println);

                    //----for findByName-----
         // Collection<Person> pp= people.findByName("pratima");
           //pp.forEach(System.out::println);

                   //-----for updating---
           // people.update(new Person(3,"papa","Bisht"));
           //people.findAll().forEach(System.out::println);

                //----for deletById----
           //people.deleteById(4);
           //people.findAll().forEach(System.out::println);

           //---------------For todoItemsImpl------------------------------------------------
           //------------------------------------------------------------------------------


                      //--for creating TodoItems List-----
           TodoItems todoItems= new TodoItermsImpl(connection);
           //todoItems.create(new Todo("change the colour","car no volvo300-set blue colour", LocalDate.of(2025, 12, 30),true,5));
           // todoItems.findAll().forEach(System.out::println);

                           //--for findAll---
              //todoItems.findAll().forEach(System.out::println);


                     //---for findById---
          // Todo fId= todoItems.findById(1);
          // System.out.println("Task information by id is:"+fId);


                      //-----for findByDoneStatus--------------
           //Collection<Todo> fByDone  = todoItems.findByDoneStatus(false);
           // fByDone.forEach(System.out::println);

                     //------findByASSignee_id
           //Collection<Todo> fBYAssignee     =todoItems.findByAssignee(3);
           //fBYAssignee.forEach(System.out::println);

                     //-------for fByAssignee_name
           Collection<Todo>  taskList   =todoItems.findByAssignee(new Person("papa","Bisht"));
              taskList.forEach(System.out::println);

                      //------for findByUnassignedTodoItems---
              // todoItems.findByUnassignedTodoItems().forEach( System.out::println);


                               //---for update
                   // todoItems.update(new Todo(7,"bring milk","from Stockholmshop Rs 300",LocalDate.of(2025,12,6),true,3));

                             //----for delete
                  //boolean dBYID   = todoItems.deleteById(4);
                  // System.out.println("Is deleted succussfully:"+dBYID);

       } catch (SQLException e) {
           System.err.println("❌ Error: " + e.getMessage());

       }
    }
}
