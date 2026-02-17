package org.example.dao;
import org.example.connection.PhoneDbConnection;
import org.example.entity.Phone;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhoneDaoImpl implements PhoneDao {
    @Override
    public List<Phone> findAll() {
        List<Phone> phoneList = new ArrayList<>();
        String sql = "select * from phones";
        try (Connection con = PhoneDbConnection.getConnection();) {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Phone ph = new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate"));
                phoneList.add(ph);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return phoneList;
    }

    @Override
    public void addPhone(Phone ph) {
        Connection con = PhoneDbConnection.getConnection();
        String sql = "insert into phones(name, brand, cost, purchaseDate) values(?,?,?,?)";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, ph.getName());
            st.setString(2, ph.getBrand());
            st.setDouble(3, ph.getCost());
            st.setString(4, ph.getPurchasedDate());
            int rowsAffected = st.executeUpdate();
            System.out.println("rows affected: " + rowsAffected);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deletePhoneById(int id) {
        String sql = "delete from phones where id=?";
        try (Connection con = PhoneDbConnection.getConnection();) {
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, id);
            int rowsAffected = st.executeUpdate();
            System.out.println("deleted row with id :" + id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Phone> sortByNameDesc() {
        List<Phone> sortedList = new ArrayList<>();
        String sql = "select * from phones order by name desc";
        Connection con = PhoneDbConnection.getConnection();
        try {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Phone ph = new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate"));
                sortedList.add(ph);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Phone> sortByCostDesc() {
        List<Phone> sortedList = new ArrayList<>();
        String sql = "select * from phones order by cost desc";
        Connection con = PhoneDbConnection.getConnection();
        try {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Phone ph = new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate"));
                sortedList.add(ph);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public java.util.List<Phone> sortByPurchasedDate() {
        List<Phone> sortedList = new ArrayList<>();
        String sql = "select * from phones order by purchaseDate desc";
        Connection con = PhoneDbConnection.getConnection();
        try {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Phone ph = new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate"));
                sortedList.add(ph);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Phone> sortByBrandDesc() {
        List<Phone> sortedList = new ArrayList<>();
        String sql = "select * from phones order by brand desc";
        try (Connection con = PhoneDbConnection.getConnection()) {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                sortedList.add(new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sortedList;
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        List<Phone> phoneList = new ArrayList<>();
        String sql = "select * from phones where brand=?";
        try (Connection con = PhoneDbConnection.getConnection()) {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, brand);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                phoneList.add(new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return phoneList;
    }

    @Override
    public List<Phone> filterByName(String name) {
        List<Phone> phoneList = new ArrayList<>();
        String sql = "select * from phones where name=?";
        try (Connection con = PhoneDbConnection.getConnection()) {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, name);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                phoneList.add(new Phone(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getDouble("cost"), rs.getString("purchaseDate")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return phoneList;
    }
}
