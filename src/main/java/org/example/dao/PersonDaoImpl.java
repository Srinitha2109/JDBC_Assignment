package org.example.dao;

import org.example.connection.DatabaseConnection;
import org.example.entity.Person;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDaoImpl implements PersonDao {

    @Override
    public List<Person> findAll() {
        List<Person> persons = new ArrayList<>();
        Connection con = DatabaseConnection.getConnection();
        String sql = "select * from person";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Person p = new Person(rs.getInt("id"), rs.getString("fname"), rs.getString("lname"));
                persons.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return persons;
    }

    @Override
    public void addPerson(Person p) {
        Connection con = DatabaseConnection.getConnection();
        String sql = "insert into person(fname,lname) values(?,?)";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, p.getFname());
            st.setString(2, p.getLname());
            int rowsAffected = st.executeUpdate();
            System.out.println("Rows effected: " + rowsAffected);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Person findById(int id) {
       String sql = "Select * from person where id=?";
        try(Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1,id);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
               return new Person(rs.getInt("id"), rs.getString("fname"), rs.getString("lname"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }


    @Override
    public Person findByNameContaining(String name) {
        String sql="select * from person where fname like ?";
        try(Connection con = DatabaseConnection.getConnection();) {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, "%" + name + "%");
            ResultSet rs = st.executeQuery();
            if(rs.next()){
               return new Person(rs.getInt("id"), rs.getString("fname"), rs.getString("lname"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Person> findFnameBySortDesc(){
        List<Person> sortedList = new ArrayList<>();
        String sql = "select * from person order by fname desc";

        try (Connection con = DatabaseConnection.getConnection();){
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Person p = new Person(rs.getInt("id"), rs.getString("fname"), rs.getString("lname"));
                sortedList.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }
    @Override
    public int existsById(int id){
        return findById(id) != null ? 1 : 0;
    }
}
