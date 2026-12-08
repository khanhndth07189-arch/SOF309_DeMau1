import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongMangSoNguyenTest {
    private TinhTongMangSoNguyen tinhTongMangSoNguyen;

    @BeforeEach
    void setUp() {
        tinhTongMangSoNguyen = new TinhTongMangSoNguyen();
    }

    // Bien HL: 1, 2, 999, 1000
    @Test
    public void HL_bien1() {
        int thucTe = tinhTongMangSoNguyen.tinhTong(new int[]{1});
        int mongMuon = 1;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien2() {
        int thucTe = tinhTongMangSoNguyen.tinhTong(new int[]{2});
        int mongMuon = 2;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien999() {
        int thucTe = tinhTongMangSoNguyen.tinhTong(new int[]{999});
        int mongMuon = 999;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien1000() {
        int thucTe = tinhTongMangSoNguyen.tinhTong(new int[]{1000});
        int mongMuon = 1000;
        assertEquals(mongMuon, thucTe);
    }

    // Bien KHl: 0, 1001
    @Test
    public void KHL_bien0() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongMangSoNguyen.tinhTong(new int[]{0, 0}));
    }

    @Test
    public void KHL_bien1001() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongMangSoNguyen.tinhTong(new int[]{1001, 1001}));
    }

    // Phan vung tuong duong (EP) HL
    @Test
    public void HL_phanVungTuongDuong() {
        int thucTe = tinhTongMangSoNguyen.tinhTong(new int[]{100, 200, 300});
        int mongMuon = 600;
        assertEquals(mongMuon, thucTe);
    }

    // Validate mang ko de trong
    @Test
    public void KHL_mangRong() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongMangSoNguyen.tinhTong(new int[]{}));
    }

    @Test
    public void KHL_mangNull() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongMangSoNguyen.tinhTong(null));
    }
}