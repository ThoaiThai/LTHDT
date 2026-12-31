package chuong2;

public class main {
    public static void main(String[] args) {

        // B1: Tao 2 doi tuong san pham

        SanPham sp1 = new SanPham();

        SanPham sp2 = new SanPham();

        // B2: Nhap thong tin 2 san pham

        System.out.println("Nhap san pham 1:");

        sp1.nhap();

        System.out.println("Nhap san pham 2:");

        sp2.nhap();

        // B3: Xuat thong tin 2 san pham

        System.out.println("\nThong tin san pham 1:");

        sp1.xuat();

        System.out.println("\nThong tin san pham 2:");
        sp2.xuat();
}
}
