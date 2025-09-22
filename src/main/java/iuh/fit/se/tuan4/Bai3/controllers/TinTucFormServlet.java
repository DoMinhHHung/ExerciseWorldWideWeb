package iuh.fit.se.tuan4.Bai3.controllers;

import iuh.fit.se.tuan4.Bai3.dao.QuanLyTinTuc;
import iuh.fit.se.tuan4.Bai3.entities.TinTuc;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/Bai3/TinTucFormServlet")
public class TinTucFormServlet extends HttpServlet {
    private QuanLyTinTuc qltt;

    @Override
    public void init() throws ServletException {
        qltt = (QuanLyTinTuc) getServletContext().getAttribute("QuanLyTinTuc");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/TinTucForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String tieuDe = req.getParameter("tieuDe");
        String noiDung = req.getParameter("noiDung");
        String lienKet = req.getParameter("lienKet");
        String ngayDang = req.getParameter("ngayDang");
        String maDMStr = req.getParameter("maDM");
        String error = null;
        if (tieuDe == null || tieuDe.isEmpty() || noiDung == null || noiDung.isEmpty() || lienKet == null || lienKet.isEmpty() || ngayDang == null || ngayDang.isEmpty() || maDMStr == null || maDMStr.isEmpty()) {
            error = "Vui lòng nhập đầy đủ thông tin.";
        }
        int maDM = 0;
        try {
            maDM = Integer.parseInt(maDMStr);
        } catch (Exception e) {
            error = "Mã danh mục không hợp lệ.";
        }
        if (error != null) {
            req.setAttribute("error", error);
            req.getRequestDispatcher("/views/TinTucForm.jsp").forward(req, resp);
            return;
        }
        TinTuc tinTuc = new TinTuc(0, tieuDe, noiDung, lienKet, maDM);
        try {
            qltt.themTinTuc(tinTuc);
            resp.sendRedirect(req.getContextPath() + "/danhsach?maDM=" + maDM);
        } catch (SQLException e) {
            req.setAttribute("error", "Lỗi khi thêm tin tức: " + e.getMessage());
            req.getRequestDispatcher("/views/TinTucForm.jsp").forward(req, resp);
        }
    }
}
