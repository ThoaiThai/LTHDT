package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai3 {
  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        ArrayList<String> sv = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) sv.add(sc.nextLine());
        System.out.println("SV: " + sv);
        System.out.println("Tong SV: " + sv.size());
    }
}   

