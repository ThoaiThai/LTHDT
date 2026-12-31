package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai2 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        ArrayList<Double> ds = new ArrayList<>();
        int n = sc.nextInt();
        double tong = 0;
        for (int i = 0; i < n; i++) {
            double x = sc.nextDouble();
            ds.add(sc.nextInt());
            tong += x;
        }
        System.out.println("DS: " + ds);
        System.out.println("Tong: " + tong);
        System.out.println("TBC: " + (n > 0 ? tong / n : 0));
    }
}

