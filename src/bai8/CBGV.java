/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai8;

/**
 *
 * @author tnfb0
 */
import java.util.Scanner;

public class CBGV extends Nguoi {
    private double luongCung;
    private double thuong;
    private double phat;
    private double luongThucLinh;

    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap luong cung: ");
        luongCung = sc.nextDouble();
        System.out.print("Nhap thuong: ");
        thuong = sc.nextDouble();
        System.out.print("Nhap phat: ");
        phat = sc.nextDouble();
        sc.nextLine(); // bỏ dòng thừa
        tinhLuongThucLinh();
    }

    private void tinhLuongThucLinh() {
        luongThucLinh = luongCung + thuong - phat;
    }

    public double getLuongThucLinh() {
        return luongThucLinh;
    }

    public void hienThi() {
        super.hienThi();
        System.out.println("Luong cung: " + luongCung);
        System.out.println("Thuong: " + thuong);
        System.out.println("Phat: " + phat);
        System.out.println("Luong thuc linh: " + luongThucLinh);
    }
}
