package iuh.fit.se.test_tuan5.dao;

import iuh.fit.se.test_tuan5.entities.NhaCungCap;


import java.util.List;

public interface NhaCungCapDAO {
    List<NhaCungCap> getAll() throws Exception;
    List<NhaCungCap> search(String keyword) throws Exception;
    NhaCungCap findById(String maNCC) throws Exception;
}
