/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai8;

/**
 *
 * @author tnfb0
 */
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyCBGV {
    private ArrayList<CBGV> danhSach;

    public QuanLyCBGV() {
        danhSach = new ArrayList<>();
    }

    public void nhapDanhSach(Scanner sc) {
        System.out.print("Nhap so luong can bo giao vien: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin CBGV thu " + (i + 1) + ":");
            CBGV cb = new CBGV();
            cb.nhap(sc);
            danhSach.add(cb);
        }
    }

    public void hienThiTatCa() {
        System.out.println("\n=== Danh sach CBGV ===");
        for (CBGV cb : danhSach) {
            cb.hienThi();
            System.out.println("-----------------------");
        }
    }

    public void hienThiLuongTren8Trieu() {
        System.out.println("\n=== CBGV co luong thuc linh >= 8 trieu ===");
        for (CBGV cb : danhSach) {
            if (cb.getLuongThucLinh() >= 8000000) {
                cb.hienThi();
                System.out.println("-----------------------");
            }
        }
    }
}
