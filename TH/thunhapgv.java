import java.util.Scanner;
class GiaoVien {
    String maNgach;
    String hoTen;
    long luongCoBan;

    public GiaoVien(String maNgach, String hoTen, long luongCoBan) {
        this.maNgach = maNgach;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    public int bacLuong() {
        return Integer.parseInt(maNgach.substring(2));
    }

    public long phuCap() {
        String chucVu = maNgach.substring(0, 2);

        if (chucVu.equals("HT")) return 2000000;
        if (chucVu.equals("HP")) return 900000;
        return 500000;
    }

    public long thuNhap() {
        return luongCoBan * bacLuong() + phuCap();
    }
}
public class thunhapgv {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String ma = sc.nextLine();
        String ten = sc.nextLine();
        long luong = sc.nextLong();

        GiaoVien gv = new GiaoVien(ma, ten, luong);

        System.out.println(ma + " " + ten + " " +
                gv.bacLuong() + " " +
                gv.phuCap() + " " +
                gv.thuNhap());
    }
}
