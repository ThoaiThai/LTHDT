package chuong2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class Bai5Sinhvien {
    Scanner sc = new Scanner(System.in);
    ArrayList<String> ds = new ArrayList<>(); //Khai bao dt ds de chua du lieu
    //ham nhap
    void nhap(){
        System.out.println("---------------------------");
        System.out.println("Nhap so luong ten tu ban phim: ");
        int n = sc.nextInt();
        sc.nextLine(); //Xoa bo dem
        for(int i=0;i<n;i++){
            System.out.println("Nhap ho ten thu "+(0+1));
            ds.add(sc.nextLine());
        }
    }
    //Ham xuat
    void xuat(){
        System.out.println("---------------------------");
        System.out.println("Xuat danh sach ho ten vua nhap!");
        System.out.println(ds);
    }
    void sapXep(){
        System.out.println("---------------------------");
        System.out.println("Sap xep danh sach ten giam dan!");
        Collections.sort(ds); //Sap xep tang
        Collections.reverse(ds); //Dao nguoc thu tu
        System.out.println(ds);
    }
    void ngauNhien(){
        System.out.println("---------------------------");
        System.out.println("Danh sach xuat ngau nhien!");
        Collections.shuffle(ds); //Danh sach ngau nhien
        System.out.println(ds);
    }
    void xoa(){
        System.out.println("---------------------------");
        System.out.println("Xoa ten trong danh sach!");
        String xoa = sc.nextLine();
        boolean timThay=false;
        for(int i=0;i<ds.size();i++){
            if(ds.get(i).equalsIgnoreCase(xoa)){
                ds.remove(i);
                timThay=true;
            }
        }
        if(!timThay){
            System.out.println("Ko tim thay ten trong ds");
        }else{
            System.out.println("Da tim thay");
            System.out.println(ds);
        }
    }
    void menu(){
        int chon;
        do {
            System.out.println("Menu voi nhap cac so: 1-> nhap; 2-> xuat; 3->sap xep...");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    sapXep();
                    break;
                case 4:
                    ngauNhien();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh!");
                    break;
                default:
                    break;
            }
        } while (chon!=6);
    }
    public static void main(String[] args) {
        Bai5Sinhvien m1 = new Bai5Sinhvien(); 
        m1.menu();
    }
}


