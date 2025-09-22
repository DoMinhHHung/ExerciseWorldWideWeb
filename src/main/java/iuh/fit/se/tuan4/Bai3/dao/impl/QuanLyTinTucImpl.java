package iuh.fit.se.tuan4.Bai3.dao.impl;

import iuh.fit.se.tuan4.Bai3.dao.QuanLyTinTuc;
import iuh.fit.se.tuan4.Bai3.entities.TinTuc;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuanLyTinTucImpl implements QuanLyTinTuc {
    private final DataSource dataSource;

    public QuanLyTinTucImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<TinTuc> getTinTucTheoDanhMuc(int maDM) throws SQLException {
        List<TinTuc> list = new ArrayList<>();
        String sql = "select * from tin_tuc where maDM = ?";
        try (
                Connection con = (Connection) this.dataSource.getConnection();
                PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(new TinTuc(
                        rs.getInt("MATT"),
                        rs.getString("TIEUDE"),
                        rs.getString("NOIDUNG"),
                        rs.getString("LIENKET"),
                        rs.getInt("MADM")
                ));
            }
            return list;
        }
    }

    @Override
    public boolean themTinTuc(TinTuc tinTuc) throws SQLException {
        String sql = "INSERT INTO TINTUC (TIEUDE, NOIDUNGTT, LIENKET, MADM) VALUES (?, ?, ?, ?)";
        try (
                Connection con = (Connection) this.dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ){
            ps.setString(1, tinTuc.getTieuDe());
            ps.setString(2, tinTuc.getNoiDung());
            ps.setString(3, tinTuc.getLienKet());
            ps.setInt(4, tinTuc.getMaDM());
            return ps.executeUpdate() > 0;

        }

    }

    @Override
    public boolean xoaTinTuc(int maTinTuc) throws SQLException {
        String sql = "DELETE FROM TINTUC WHERE MATT=?";
        try (
                Connection con = (Connection) this.dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ){
            ps.setInt(1, maTinTuc);
            return ps.executeUpdate()>0;
        }
    }
}
