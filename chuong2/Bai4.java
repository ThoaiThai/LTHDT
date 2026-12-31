package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai4 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        ArrayList<Integer> ds = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
         ds.add(sc.nextInt());   
        }
        Collections.sort(ds);
        System.out.println("Tang: " + ds);
        ds.sort(Collections.reverseOrder());
        System.out.println("Giam: " + ds);
    }
} 

