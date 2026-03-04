import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Student {
    private String MSSV;
    private String hoten;
    private LocalDate ngaysinh;
    private String nganh;
    private Double DTB;
    private String lop;

    public Student (String MSSV, String hoten, LocalDate ngaysinh, String nganh, Double DTB, String lop){
        this.MSSV = MSSV;
        this.hoten = hoten;
        this.ngaysinh = ngaysinh;
        this.nganh = nganh;
        this.DTB = DTB;
        this.lop = lop;
    }

    public String getMSSV() {
        return MSSV;
    }

    public void setMSSV(String MSSV) {
        this.MSSV = MSSV;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public LocalDate getNgaysinh() {
        return ngaysinh;
    }

    public void setNgaysinh(LocalDate ngaysinh) {
        this.ngaysinh = ngaysinh;
    }

    public Double getDTB() {
        return DTB;
    }

    public void setDTB(Double DTB) {
        this.DTB = DTB;
    }

    public String getNganh() {
        return nganh;
    }

    public void setNganh(String nganh) {
        this.nganh = nganh;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    @Override
    public String toString() {
        return "MSSV: " + MSSV +
                " Ho ten: " + hoten +
                " Ngay sinh: " + ngaysinh +
                " Nganh: " + nganh +
                " DTB: " + DTB +
                " Lop: " + lop;
    }

    //them sv
    public static void addSV(Student sv) {

        String sql = "INSERT INTO sinhvien VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sv.MSSV);
            ps.setString(2, sv.hoten);
            ps.setDate(3, java.sql.Date.valueOf(sv.ngaysinh));
            ps.setString(4, sv.nganh);
            ps.setDouble(5, sv.DTB);
            ps.setString(6, sv.lop);

            ps.executeUpdate();
            System.out.println("Them thanh cong!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //xoa sv
    public static void deleteSV(String msv){
        String sql = "DELETE FROM sinhvien WHERE maSV = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,msv);
            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Da xoa thanh cong!");
            } else {
                System.out.println("Khong tim thay MSV!");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //cap nhat sv
    public static void updateSV(Student sv) {
        String sql = "UPDATE sinhvien SET hoTen=?, ngaySinh=?, nganh=?, diemTB=?, lop=? WHERE maSV=?";

        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,sv.hoten);
            ps.setDate(2,java.sql.Date.valueOf(sv.ngaysinh));
            ps.setString(3, sv.nganh);
            ps.setDouble(4, sv.DTB);
            ps.setString(5, sv.lop);
            ps.setString(6, sv.MSSV);

            int rows = ps.executeUpdate();
            if(rows > 0){
                System.out.println("Cap nhat thanh cong!");
            } else {
                System.out.println("Khong tim thay MSSV!");
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    //lay tat ca sinh vien
    public static List<Student> laySV() {
        String sql = "SELECT * FROM sinhvien";
        List<Student> list = new ArrayList<>();
        try(Connection conn = ConnectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Student sv = new Student(
                        rs.getString("maSV"),
                        rs.getString("hoTen"),
                        rs.getDate("ngaySinh").toLocalDate(),
                        rs.getString("nganh"),
                        rs.getDouble("diemTB"),
                        rs.getString("lop")
                );
                list.add(sv);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    //lay sv cung lop
    public static List<Student> svCungLop(String lop){
        String sql = "SELECT * FROM sinhvien WHERE lop = ?";
        List<Student> list = new ArrayList<>();

        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, lop);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student sv = new Student(
                        rs.getString("maSV"),
                        rs.getString("hoTen"),
                        rs.getDate("ngaySinh").toLocalDate(),
                        rs.getString("nganh"),
                        rs.getDouble("diemTB"),
                        rs.getString("lop")
                );
                list.add(sv);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    //lay sinh vien cung nganh
    public static List<Student> svCungNganh(String nganh){
        String sql = "SELECT * FROM sinhvien WHERE nganh = ?";
        List<Student> list = new ArrayList<>();

        try(Connection conn = ConnectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, nganh);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                        rs.getString("maSV"),
                        rs.getString("hoTen"),
                        rs.getDate("ngaySinh").toLocalDate(),
                        rs.getString("nganh"),
                        rs.getDouble("diemTB"),
                        rs.getString("lop")
                ));
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    //sap xep cao -> thap theo dtb
    public static List<Student> sortByDTB() {
        String sql = "SELECT * FROM sinhvien ORDER BY diemTB DESC";
        List<Student> list = new ArrayList<>();
        try(Connection conn = ConnectDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                        rs.getString("maSV"),
                        rs.getString("hoTen"),
                        rs.getDate("ngaySinh").toLocalDate(),
                        rs.getString("nganh"),
                        rs.getDouble("diemTB"),
                        rs.getString("lop")
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    //lay sv cung thang sinh
    public static List<Student> svCungThang(int month) {
        String sql = "SELECT * FROM sinhvien WHERE MONTH(ngaysinh) = ?";
        List<Student> list = new ArrayList<>();

        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, month);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                        rs.getString("maSV"),
                        rs.getString("hoTen"),
                        rs.getDate("ngaySinh").toLocalDate(),
                        rs.getString("nganh"),
                        rs.getDouble("diemTB"),
                        rs.getString("lop")
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
}
