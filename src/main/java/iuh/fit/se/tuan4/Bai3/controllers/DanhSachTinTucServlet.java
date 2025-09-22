package iuh.fit.se.tuan4.Bai3.controllers;

import iuh.fit.se.tuan4.Bai2.dao.ProductDAO;
import iuh.fit.se.tuan4.Bai2.dao.impl.ProductDAOImpl;
import iuh.fit.se.tuan4.Bai3.dao.QuanLyTinTuc;
import iuh.fit.se.tuan4.Bai3.dao.impl.QuanLyTinTucImpl;
import iuh.fit.se.tuan4.Bai3.entities.TinTuc;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/danhsach")
public class DanhSachTinTucServlet extends HttpServlet {
    @Resource(name = "jdbc/qldm")
    private DataSource dataSource;

    private QuanLyTinTuc qltt;
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.qltt = new QuanLyTinTucImpl(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int maDM = Integer.parseInt(req.getParameter("maDM"));
        try {
            List<TinTuc> list = qltt.getTinTucTheoDanhMuc(maDM);
            req.setAttribute("tinTucList", list);
            req.getRequestDispatcher("/views/DanhSachTinTuc.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
