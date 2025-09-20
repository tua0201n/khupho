public class Nguoi {
    private String hoTen_2138;
    private String ngaySinh_2138;
    private String ngheNghiep_2138;

    public Nguoi(String hoTen_2138, String ngaySinh_2138, String ngheNghiep_2138) {
        this.hoTen_2138 = hoTen_2138;
        this.ngaySinh_2138 = ngaySinh_2138;
        this.ngheNghiep_2138 = ngheNghiep_2138;
    }

    public String getHoTen_2138() { return hoTen_2138; }
    public String getNgaySinh_2138() { return ngaySinh_2138; }
    public String getNgheNghiep_2138() { return ngheNghiep_2138; }

    public int getTuoi_2138(int namHienTai_2138) {
        // Lấy năm sinh từ ngày sinh (định dạng: dd/MM/yyyy hoặc yyyy)
        int namSinh_2138;
        if (ngaySinh_2138.length() == 4) {
            namSinh_2138 = Integer.parseInt(ngaySinh_2138);
        } else {
            namSinh_2138 = Integer.parseInt(ngaySinh_2138.substring(ngaySinh_2138.lastIndexOf("/") + 1));
        }
        return namHienTai_2138 - namSinh_2138;
    }

    public void hienThiThongTin_2138() {
        System.out.printf("Họ tên: %s, Ngày sinh: %s, Nghề nghiệp: %s%n",
                hoTen_2138, ngaySinh_2138, ngheNghiep_2138);
    }
}