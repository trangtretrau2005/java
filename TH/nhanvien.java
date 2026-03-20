import java.util.Scanner;

class customer {
    String ma = "00001";
    String ten;
    String gioiTinh;
    String ngaySinh;
    String diaChi;
    String maSoThue;
    String ngayKy;

    public void nhap(Scanner sc) {
        ten = sc.nextLine();
        gioiTinh = sc.nextLine();
        ngaySinh = sc.nextLine();
        diaChi = sc.nextLine();
        maSoThue = sc.nextLine();
        ngayKy = sc.nextLine();
    }

    public void in() {
        System.out.println(ma + " " + ten + " " + gioiTinh + " " + ngaySinh + " " + diaChi + " " + maSoThue + " " + ngayKy);
    }
}
public class nhanvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        customer nv = new customer();
        nv.nhap(sc);
        nv.in();
    }
}
