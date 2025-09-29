package iuh.fit.se.test_tuan5.controllers;

import iuh.fit.se.test_tuan5.dao.DienThoaiDAO;
import iuh.fit.se.test_tuan5.dao.impl.DienThoaiDAOImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/QuanLyFormServlet")
public class QuanLyFormServlet extends HttpServlet {
    @Resource(name = "jdbc/qlsp")
    private DataSource dataSource;
    private DienThoaiDAO dienThoaiDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.dienThoaiDAO = new DienThoaiDAOImpl(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String keyword = req.getParameter("keyword");
            java.util.List<iuh.fit.se.test_tuan5.entities.DienThoai> list;
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                list = dienThoaiDAO.search(keyword.trim());
            } else {
                list = dienThoaiDAO.getAll();
            }
            
            req.setAttribute("list", list);
            req.getRequestDispatcher("/views/QuanLyForm.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String maDT = req.getParameter("maDT");
        String maNCC = req.getParameter("maNCC");
        try {
            dienThoaiDAO.delete(maDT);
            resp.sendRedirect("QuanLyFormServlet");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
