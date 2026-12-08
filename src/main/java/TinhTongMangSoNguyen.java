public class TinhTongMangSoNguyen {

    public int tinhTong (int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Mang ko dc de trong");
        }

        int tong = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 1 || arr[i] > 1000) {
                throw new IllegalArgumentException("Khoang hop le la tu 1 - 1000");
            }
            tong += arr[i];
        }
        return tong;
    }
}
