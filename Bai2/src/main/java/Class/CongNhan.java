package Class;

import java.util.Scanner;

public class CongNhan extends CanBo {
    private String bac;
    
    public CongNhan(){
        
    }
    
    public CongNhan(String hoTen, String ngaySinh, String gioiTinh, String diaChi){
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.bac = bac;
    }
    
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("\tNhap bac:"); bac = sc.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tBac:" +bac);
    }
}
