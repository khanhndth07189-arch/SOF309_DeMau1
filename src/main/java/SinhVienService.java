import java.util.*;

public class SinhVienService {
    private List<SinhVien> dsSinhVien = new ArrayList<>();

    public void themSV(SinhVien sv) {
        dsSinhVien.add(sv);
    }

    public boolean suaSV(SinhVien svMoi) {
        // Validate doi tuong ko dc null
        if (svMoi == null) {
            throw new IllegalArgumentException("Doi tuong SV ko dc null");
        }
        // Validate diem phai tu 0 - 10
        if (svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f) {
            throw new IllegalArgumentException("Diem phai tu 0 - 10");
        }
        // Validate cac truong ko dc de trong
        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty() ||
            svMoi.getTen() == null || svMoi.getTen().trim().isEmpty() ||
            svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong ko dc de ");
        }
        // Them thong tin SV
        for (SinhVien sv : dsSinhVien) {
            if (sv.getMaSV().equals(svMoi.getMaSV())) {
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
            return true;
            }
        }
        throw new IllegalArgumentException("Ko tim thay ma SV");
    }
}
