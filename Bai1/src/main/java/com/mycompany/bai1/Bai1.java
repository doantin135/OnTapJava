package com.mycompany.bai1;

import Class.PhanSo;
import java.util.Scanner;

public class Bai1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PhanSo ps1 = new PhanSo();
        PhanSo ps2 = new PhanSo();
        PhanSo psTong;

        System.out.println("Nhap vao phan so thu nhat:");
        ps1.nhapPS(sc);
        System.out.println("Nhap vao phan so thu hai:");
        ps2.nhapPS(sc);

        // Tính tổng 2 phân số
        psTong = ps1.congPS(ps2);

        // Hiển thị kết quả
        System.out.println("\nPhan so thu nhat la:");
         ps1.hienThiPS();
        System.out.println("\nPhan so thu hai la:");
        ps2.hienThiPS();
        System.out.println("\nTong phan so la:");
        psTong.hienThiPS();

        sc.close();
    }
}
