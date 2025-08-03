package Class;

import java.util.Scanner;

public class KySu extends CanBo {
    private String nganhDaoTao;
    
    public KySu(){
        
    }
    
    public KySu(String hoTen, String ngaySinh, String gioiTinh, String diaChi){
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.nganhDaoTao = nganhDaoTao;
    }
    
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("\tNhap nganh dao tao"); nganhDaoTao = sc.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tNganh dao tao:" +nganhDaoTao);
    }
}
