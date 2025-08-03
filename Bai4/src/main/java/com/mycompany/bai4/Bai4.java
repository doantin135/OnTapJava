package com.mycompany.bai4;

import Class.TuyenSinh;
import java.util.Scanner;

public class Bai4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        TuyenSinh dsTuyenSinh = new TuyenSinh();
        
        System.out.println("nhap vao danh sach thi sinh:");
        dsTuyenSinh.nhapDanhSach(sc);
        
        System.out.println("Danh sach thi sinh du thi la:");
        dsTuyenSinh.hienThiDanhSach();
        
        System.out.println("Nhap so bao danh can tim:");
        int soBaoDanh = sc.nextInt();
        sc.nextLine();
        
        dsTuyenSinh.timKiemThiSinh(soBaoDanh);
        
        sc.close();
    }
}
