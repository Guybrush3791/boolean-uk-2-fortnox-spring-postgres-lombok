package org.booleanuk.mvc_db_demo.model.pojo;

import lombok.Data;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class Customer {

    private int id;

    private String name;
    private String email;
    private String address;
    private String phone;

    public Customer(String name, String email, String address, String phone) {

        setName(name);
        setEmail(email);
        setAddress(address);
        setPhone(phone);
    }
    public Customer(ResultSet rs) throws SQLException {

        id = rs.getInt("id");

        name = rs.getString("name");
        email = rs.getString("email");
        address = rs.getString("address");
        phone = rs.getString("phone");
    }
}
