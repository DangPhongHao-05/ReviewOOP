import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Client {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while (true){
            System.out.println("\n QUAN LY SINH VIEN");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Xoa sinh vien");
            System.out.println("3. Sua sinh vien");
            System.out.println("4. In tat ca sinh vien");
            System.out.println("5. In theo lop");
            System.out.println("6. In theo nganh");
            System.out.println("7. Sap xep theo DTB");
            System.out.println("8. In theo thang sinh");

            int chon = Integer.parseInt(sc.nextLine());

            switch (chon){
                case 1: thenSV(); break;
                case 2: xoaSV(); break;
                case 3: capNhatSV();break;
                case 4: getAllSV(); break;
                case 5: getSVCungLop(); break;
                case 6: getSVCungNganh(); break;
                case 7: sapXep();break;
                case 8: layThangSinh(); break;
            }
        }
    }

    public static void thenSV() {
        System.out.print("Nhap MSSV: ");
        String msv = sc.nextLine();

        System.out.print("Nhap ho ten: ");
        String hoten = Validator.chuanHoaTen(sc.nextLine());

        System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
        LocalDate ns = LocalDate.parse(sc.nextLine());

        if (!Validator.checkTuoi(ns)) {
            System.out.println("Tuoi khong hop le!");
            return;
        }

        System.out.print("Nhap nganh (CNTT/KTPM): ");
        String nganh = sc.nextLine();

        if (!Validator.checkNganh(nganh) ||
                !Validator.checkMSV(msv, nganh)) {
            System.out.println("Ma sinh vien hoac nganh khong hop le!");
            return;
        }

        System.out.print("Nhap DTB: ");
        double dtb = Double.parseDouble(sc.nextLine());

        if (!Validator.checkDTB(dtb)) {
            System.out.println("DTB khong hop le!");
            return;
        }

        System.out.print("Nhap lop: ");
        String lop = sc.nextLine();

        Student sv = new Student(msv, hoten, ns, nganh, dtb, lop);
        Student.addSV(sv);
    }

    public static void xoaSV(){
        System.out.print("Nhap MSSV: ");
        String msv = sc.nextLine();
        Student.deleteSV(msv);
    }
    public static void capNhatSV(){
        System.out.print("Nhap MSSV: ");
        String msv = sc.nextLine();

        System.out.print("Nhap ho ten: ");
        String hoten = Validator.chuanHoaTen(sc.nextLine());

        System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
        LocalDate ns = LocalDate.parse(sc.nextLine());

        if (!Validator.checkTuoi(ns)) {
            System.out.println("Tuoi khong hop le!");
            return;
        }

        System.out.print("Nhap nganh (CNTT/KTPM): ");
        String nganh = sc.nextLine();

        if (!Validator.checkNganh(nganh) ||
                !Validator.checkMSV(msv, nganh)) {
            System.out.println("Ma sinh vien hoac nganh khong hop le!");
            return;
        }

        System.out.print("Nhap DTB: ");
        double dtb = Double.parseDouble(sc.nextLine());

        if (!Validator.checkDTB(dtb)) {
            System.out.println("DTB khong hop le!");
            return;
        }

        System.out.print("Nhap lop: ");
        String lop = sc.nextLine();

        Student sv = new Student(msv, hoten, ns, nganh, dtb, lop);
        Student.updateSV(sv);
    }

    public static void getAllSV(){
        List<Student> list = Student.laySV();
        if(list.isEmpty()){
            System.out.println("Khong co sinh vien");
            return;
        }

        for (Student sv: list){
            System.out.println(sv);
        }
    }

    public static void getSVCungLop(){
        System.out.print("Nhap lop: ");
        String lop = sc.nextLine().trim();

        List<Student> list = Student.svCungLop(lop);
        if(list.isEmpty()){
            System.out.println("Khong co sinh vien");
            return;
        }

        for (Student sv: list){
            System.out.println(sv);
        }
    }

    public static void getSVCungNganh(){
        System.out.print("Nhap nganh: ");
        String nganh = sc.nextLine().trim();

        List<Student> list = Student.svCungNganh(nganh);
        if(list.isEmpty()){
            System.out.println("Khong co sinh vien");
            return;
        }

        for (Student sv: list){
            System.out.println(sv);
        }
    }

    public static void sapXep(){
        List<Student> list = Student.sortByDTB();

        if (list.isEmpty()){
            System.out.println("Chua co du lieu");
        }

        for (Student sv: list){
            System.out.println(sv);
        }
    }

    public static void layThangSinh(){
        System.out.print("Nhap thang: ");
        int thang = Integer.parseInt(sc.nextLine());
        List<Student> list = Student.svCungThang(thang);

        if(list.isEmpty()){
            System.out.println("Chua co du lieu");
        }

        for (Student sv : list){
            System.out.println(sv);
        }
    }
}
