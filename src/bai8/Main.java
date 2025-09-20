/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai8;

/**
 *
 * @author tnfb0
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLyCBGV ql = new QuanLyCBGV();

        ql.nhapDanhSach(sc);
        ql.hienThiTatCa();
        ql.hienThiLuongTren8Trieu();

        sc.close();
    }
}
