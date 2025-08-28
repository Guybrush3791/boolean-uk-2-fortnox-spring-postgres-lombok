package org.booleanuk.mvc_db_demo.model.repository;

import org.booleanuk.mvc_db_demo.model.pojo.Customer;
import org.postgresql.ds.PGSimpleDataSource;
import org.springframework.boot.jdbc.DataSourceUnwrapper;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class CustomerRepository {

    private static String dbUser;
    private static String dbUrl;
    private static String dbPws;

    private final Connection conn;

    static {
        try (InputStream input = new FileInputStream("src/main/resources/config.properties")) {

            Properties prop = new Properties();
            prop.load(input);

            CustomerRepository.dbUser = prop.getProperty("db.user");
            CustomerRepository.dbUrl = prop.getProperty("db.url");
            CustomerRepository.dbPws = prop.getProperty("db.pws");
        } catch (Exception e) {

            System.out.println("Oops: " + e);
        }
    }

    public CustomerRepository() throws SQLException {

        conn = getDatasource().getConnection();
    }

    private static String getConnectionUrl() {

        return dbUrl + "?user=" + dbUser + "&password=" + dbPws;
    }
    private DataSource getDatasource() {

        final PGSimpleDataSource dataSource = new PGSimpleDataSource();
        dataSource.setURL(getConnectionUrl());

        return dataSource;
    }

    public List<Customer> getCustomers() throws SQLException {

        List<Customer> customers = new ArrayList<>();

        PreparedStatement ps = conn.prepareStatement("SELECT * FROM Customer");
        ResultSet rs = ps.executeQuery();

        while (rs.next())
            customers.add(new Customer(rs));

        return customers;
    }
    public Customer getCustomerById(int id) throws SQLException {

        PreparedStatement ps = conn.prepareStatement(
        " SELECT * "
            + " FROM Customer "
            + " WHERE id=? "
        );
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        if (rs.next())
            return new Customer(rs);

        return null;
    }
    public Customer updateCustomer(Customer customer) throws SQLException {

        PreparedStatement ps = conn.prepareStatement(
            " UPDATE Customer "
                + " SET "
                    + " name= ?, "
                    + " email= ?, "
                    + " address= ?, "
                    + " phone= ? "
                + "WHERE id=?"
        );

        ps.setString(1, customer.getName());
        ps.setString(2, customer.getEmail());
        ps.setString(3, customer.getAddress());
        ps.setString(4, customer.getPhone());
        ps.setInt(5, customer.getId());

        final int affRowCount = ps.executeUpdate();

        if (affRowCount > 0)
            return getCustomerById(customer.getId());

        return null;
    }
    public Customer delete(int id) throws SQLException {

        Customer target = getCustomerById(id);

        PreparedStatement ps = conn.prepareStatement(
                " DELETE FROM Customer "
                    + "WHERE id=?"
        );

        ps.setInt(1, id);

        final int affRowCount = ps.executeUpdate();

        if (affRowCount > 0)
            return target;

        return null;
    }
    public Customer add(Customer customer) throws SQLException {

        PreparedStatement ps = conn.prepareStatement(
                " INSERT INTO Customer(name,email,address,phone) "
                + " VALUES (?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS
        );

        ps.setString(1, customer.getName());
        ps.setString(2, customer.getEmail());
        ps.setString(3, customer.getAddress());
        ps.setString(4, customer.getPhone());

        final int affRowCount = ps.executeUpdate();
        if (affRowCount > 0)
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next())
                    return getCustomerById(rs.getInt(1));
            } catch (Exception e) {

                System.err.println("Error: " + e.getMessage());
            }

        return null;
    }
}
