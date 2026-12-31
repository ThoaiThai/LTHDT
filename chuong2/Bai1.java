package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        int n =sc.nextInt();
        for(int i = 0; i < n; i++) 
        System.out.println("DS: " + ds);
        System.out.println("So luong: " + ds.size());
            ds.add(sc.nextInt());
}
}

