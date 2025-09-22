package iuh.fit.se.tuan4.Bai1.dao;

import iuh.fit.se.tuan4.Bai1.entities.User;

import java.util.List;

public interface UserDAO {
    public void addUser(User user);
    public List<User> findAll();
}
