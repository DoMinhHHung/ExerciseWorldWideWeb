package iuh.fit.se.tuan4.Bai1.controllers;

import iuh.fit.se.tuan4.Bai1.dao.UserDAO;
import iuh.fit.se.tuan4.Bai1.dao.impl.UserDAOImpl;
import iuh.fit.se.tuan4.Bai1.entities.User;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;

@WebServlet(name = "userController", urlPatterns = "/register")
public class UserControllers extends HttpServlet {
    @Resource(name = "jdbc/user")
    private DataSource dataSource;

    private UserDAO userDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.userDAO = new UserDAOImpl(this.dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("users", userDAO.findAll());
        req.getRequestDispatcher("/views/bai1/register_Result.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String fName = req.getParameter("firstName");
        String lName = req.getParameter("lastName");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String month = req.getParameter("month");
        String day = req.getParameter("day");
        String year = req.getParameter("year");
        String gender = req.getParameter("gender");
        String dob = day + "/" + month + "/" + year;

        User user = new User(0, fName, lName, email, password, dob, gender);
        userDAO.addUser(user);

        req.setAttribute("users", userDAO.findAll());
        req.getRequestDispatcher("/views/bai1/register_Result.jsp").forward(req, resp);
    }


}
