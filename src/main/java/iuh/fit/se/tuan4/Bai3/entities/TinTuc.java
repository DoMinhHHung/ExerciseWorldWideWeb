package iuh.fit.se.tuan4.Bai3.entities;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TinTuc {
    private int maTinTuc;
    private String tieuDe;
    private String noiDung;
    private String lienKet;
    private String ngayDang;
    private int maDM;

    public TinTuc(int maTinTuc, String tieuDe, String noiDung, String lienKet, int maDM) {
        this.maTinTuc = maTinTuc;
        this.tieuDe = tieuDe;
        this.noiDung = noiDung;
        this.lienKet = lienKet;
        this.maDM = maDM;
    }

    // Nếu cần constructor đầy đủ cả ngày đăng
    public TinTuc(int maTinTuc, String tieuDe, String noiDung, String lienKet, String ngayDang, int maDM) {
        this.maTinTuc = maTinTuc;
        this.tieuDe = tieuDe;
        this.noiDung = noiDung;
        this.lienKet = lienKet;
        this.ngayDang = ngayDang;
        this.maDM = maDM;
    }
}
