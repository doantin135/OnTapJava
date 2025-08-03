package com.mycompany.bai3;

import Class.QuanLySach;
import java.util.Scanner;

public class Bai3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLySach qls = new QuanLySach();
        qls.nhapDanhSachTL(sc);
        
        System.out.println("\n\nNhap loai tai lieu can tim:");
        String loai = sc.nextLine();
        qls.timLoaiTL(loai);
        
        System.out.println("\n\nNhap ma tai lieu can tim:");
        String maTL = sc.nextLine();
        qls.timMaTL(maTL);
        
        sc.close();
    }
}
