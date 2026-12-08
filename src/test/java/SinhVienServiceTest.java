import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
   private SinhVien svGoc;
   private SinhVienService service;

   @BeforeEach
    void setUp() {
       service = new SinhVienService();
       svGoc = new SinhVien("SV01", "Nguyen Danh Khanh", 17, 10, 4, "PTPM");
       service.themSV(svGoc);
   }
   // Bien diem HL: 0, 1, 9, 10
   @Test
   public void HL_suaSV_bien0() {
      SinhVien svMoi = new SinhVien("SV01", "Nguyen Danh Khanh", 17, 0, 4, "PTPM");
      assertTrue(service.suaSV(svMoi));
   }

   @Test
   public void HL_suaSV_bien1() {
      SinhVien svMoi = new SinhVien("SV01", "Nguyen Danh Khanh", 17, 1.0f, 4, "PTPM");
      assertTrue(service.suaSV(svMoi));
   }

   @Test
   public void HL_suaSV_bien9() {
      SinhVien svMoi = new SinhVien ("SV01", "Nguyen Danh Khanh", 17, 9.0f, 4, "PTPM");
      assertTrue(service.suaSV(svMoi));
   }

   @Test
   public void HL_suaSV_bien10() {
      SinhVien svMoi = new SinhVien ("SV01", "Nguyen Danh Khanh", 17, 10.0f, 4, "PTPM");
      assertTrue(service.suaSV(svMoi));
   }

   // Bien diem KHL: <0, >10
   @Test
   public void KHL_suaSV_bienDiemNhoHon0() {
      SinhVien svMoi = new SinhVien("SV01", "Nguyen Danh Khanh", 17, -1, 4, "PTPM");
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV(svMoi);});
   }
   @Test
   public void KHL_suaSV_bienDiemLonHon10() {
      SinhVien svMoi = new SinhVien("SV01", "Nguyen Danh Khanh", 17, 11, 4, "PTPM");
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV((svMoi));});
   }

   // Phan vung tuong duong HL
   @Test
   public void HL_suaSV_phanVungTuongDuong() {
      SinhVien svMoi = new SinhVien("SV01", "Nguyen Danh Khanh", 18, 10, 4, "CNTT");
      assertTrue(service.suaSV(svMoi));
      assertEquals(18, svGoc.getTuoi());
      assertEquals("CNTT", svGoc.getChuyenNganh());
   }

   // Validate cac truong ko de trong
   @Test
   public void KHL_maTrong() {
      SinhVien svMoi = new SinhVien("", "Nguyen Danh Khanh", 18, 10, 4, "CNTT");
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV((svMoi));});
   }

   @Test
   public void KHP_tenTrong() {
      SinhVien svMoi = new SinhVien("SV01", "", 18, 10, 4, "CNTT");
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV((svMoi));});
   }

   @Test
   public void KHP_chuyenNganhTrong() {
      SinhVien svMoi = new SinhVien("SV01", "Nguyen Danh Khanh", 18, 10, 4, "");
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV((svMoi));});
   }

   // Validate sinh vien ko dc null va maSV ko ton tai
   @Test
   public void KHP_suaSV_null() {
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV((null));});
   }

   @Test
   public void KHL_suaSV_maSVKoTonTai() {
      SinhVien svMoi = new SinhVien("SV99", "Nguyen Danh Khanh", 18, 10, 4, "CNTT");
      assertThrows(IllegalArgumentException.class, ()-> {service.suaSV((null));});
   }
}