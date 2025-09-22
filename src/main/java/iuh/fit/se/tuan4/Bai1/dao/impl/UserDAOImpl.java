package iuh.fit.se.tuan4.Bai1.dao.impl;

import iuh.fit.se.tuan4.Bai1.entities.User;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements iuh.fit.se.tuan4.Bai1.dao.UserDAO {
    private final DataSource dataSource;

    public UserDAOImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void addUser(User user) {
        String sql = "INSERT INTO user (fName,lName,email,password, dob, gender) VALUES (?,?,?,?,?,?)";
        try (
                Connection con = (Connection) this.dataSource.getConnection();
                PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
        ) {
            ps.setString(1, user.getFName());
            ps.setString(2, user.getLName());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getDob());
            ps.setString(6, user.getGender());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<User> findAll() {
        String sql = "SELECT * FROM user";
        List<User> list = new ArrayList<>();
        try (
                Connection con = (Connection) this.dataSource.getConnection();
                PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String fName = rs.getString("fName");
                String lName = rs.getString("lName");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String dob = rs.getString("dob");
                String gender = rs.getString("gender");
                list.add(new User(id, fName, lName, email, password, dob, gender));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
