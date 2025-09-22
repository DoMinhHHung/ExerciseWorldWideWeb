package iuh.fit.se.tuan4.Bai3.dao;

import iuh.fit.se.tuan4.Bai3.entities.TinTuc;

import java.sql.SQLException;
import java.util.List;

public interface QuanLyTinTuc {
    public List<TinTuc> getTinTucTheoDanhMuc(int maDM) throws SQLException;
    public boolean themTinTuc(TinTuc tinTuc) throws SQLException;
    public boolean xoaTinTuc(int maTT) throws SQLException;
}
