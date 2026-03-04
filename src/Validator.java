import java.time.LocalDate;
import java.time.Period;

public class Validator {
    public static boolean checkTuoi(LocalDate ngaySinh){
        int tuoi = Period.between(ngaySinh,LocalDate.now()).getYears();
        return tuoi >= 15 && tuoi <= 110;
    }

    public static boolean checkDTB(Double DTB){
        return DTB >= 0 && DTB <= 10;
    }

    public static boolean checkNganh(String nganh){
        return nganh.equals("CNTT") || nganh.equals("KTPM");
    }

    public static boolean checkMSV(String msv, String nganh){
        if(!msv.matches("\\d{10}")) return false;

        if (nganh.equals("CNTT") && msv.startsWith("455105"))
            return true;

        if (nganh.equals("KTPM") && msv.startsWith("455119"))
            return true;
        return false;
    }

    public static String chuanHoaTen(String hoTen){
        hoTen = hoTen.trim().toLowerCase();
        String[] word = hoTen.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : word) {
            sb.append(Character.toUpperCase(w.charAt(0)))
                    .append(w.substring(1))
                    .append(" ");
        }
        return sb.toString().trim();
    }
}
