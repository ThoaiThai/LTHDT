package chuong2;

import java.util.Scanner;

public class SanPham {
    private double donGia;
    private double giamGia;
    private String tenSp;

   
    public SanPham() {
    tenSp = "";
        donGia = 0;
        giamGia = 0;

    }

    // Ham tao co tham so

    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;

    }

    // B3: Tao getter va setter

    public String getTenSp() {

        return tenSp;

    }

    public double getDonGia() {
        return donGia;

    }

    public double getGiamGia() {

        return giamGia;

    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;

    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;

    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;

    }

    // B4: Tinh thue nhap khau

    public double getThueNhapKhau() {

        return donGia * 0.1;

    }

    // Nhap thong tin

    public void nhap() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");

        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");

        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");

        giamGia = sc.nextDouble();

    }

    // Xuat thong tin
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {

        // Tao doi tuong

        SanPham sp = new SanPham();

        // Goi phuong thuc

        sp.nhap();

        sp.xuat();

    }

}


