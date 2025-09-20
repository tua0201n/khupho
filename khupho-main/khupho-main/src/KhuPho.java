import java.util.ArrayList;
import java.util.Scanner;

public class KhuPho {
    private ArrayList<HoDan> danhSachHoDan_2138 = new ArrayList<>();

    public void nhapHoDan_2138(Scanner sc_2138) {
        System.out.print("Nhập số hộ dân: ");
        int n_2138 = sc_2138.nextInt();
        sc_2138.nextLine();

        for (int i_2138 = 0; i_2138 < n_2138; i_2138++) {
            System.out.println("\nNhập thông tin cho hộ dân thứ " + (i_2138 + 1));
            System.out.print("Số nhà: ");
            String soNha_2138 = sc_2138.nextLine();
            System.out.print("Số thành viên: ");
            int soTV_2138 = sc_2138.nextInt();
            sc_2138.nextLine();

            HoDan hoDan_2138 = new HoDan(soTV_2138, soNha_2138);

            for (int j_2138 = 0; j_2138 < soTV_2138; j_2138++) {
                System.out.println("  Nhập thông tin thành viên " + (j_2138 + 1));
                System.out.print("  Họ tên: ");
                String hoTen_2138 = sc_2138.nextLine();
                System.out.print("  Ngày sinh (yyyy hoặc dd/MM/yyyy): ");
                String ngaySinh_2138 = sc_2138.nextLine();
                System.out.print("  Nghề nghiệp: ");
                String ngheNghiep_2138 = sc_2138.nextLine();

                hoDan_2138.themNguoi_2138(new Nguoi(hoTen_2138, ngaySinh_2138, ngheNghiep_2138));
            }
            danhSachHoDan_2138.add(hoDan_2138);
        }
    }

    public void hienThiHoDanCoNguoiTren80_2138(int namHienTai_2138) {
        for (HoDan ho_2138 : danhSachHoDan_2138) {
            if (ho_2138.coNguoiTren80_2138(namHienTai_2138)) {
                ho_2138.hienThiThongTin_2138();
                System.out.println("-----------------");
            }
        }
    }
}