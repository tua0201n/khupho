import java.util.ArrayList;

public class HoDan {
    private int soThanhVien_2138;
    private String soNha_2138;
    private ArrayList<Nguoi> thanhVien_2138 = new ArrayList<>();

    public HoDan(int soThanhVien_2138, String soNha_2138) {
        this.soThanhVien_2138 = soThanhVien_2138;
        this.soNha_2138 = soNha_2138;
    }

    public void themNguoi_2138(Nguoi nguoi_2138) {
        thanhVien_2138.add(nguoi_2138);
    }

    public boolean coNguoiTren80_2138(int namHienTai_2138) {
        for (Nguoi n_2138 : thanhVien_2138) {
            if (n_2138.getTuoi_2138(namHienTai_2138) >= 80) {
                return true;
            }
        }
        return false;
    }

    public void hienThiThongTin_2138() {
        System.out.println("Số nhà: " + soNha_2138 + ", Số thành viên: " + soThanhVien_2138);
        for (Nguoi n_2138 : thanhVien_2138) {
            n_2138.hienThiThongTin_2138();
        }
    }
}