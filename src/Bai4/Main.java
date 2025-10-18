package Bai4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class Main {
    public static void main(String[] args) {
        try {
            Map<String, SinhVien> mapSV = new HashMap<>();

            Map<String, DeTai> mapDT = new HashMap<>();

            List<PhanCong> listHD = new ArrayList<>();

            Scanner sc = new Scanner(new File("SINHVIEN.in"));
            int soSv = Integer.parseInt(sc.nextLine());
            for (int i=0; i<soSv; i++){
                String maSv = sc.nextLine();
                String name = sc.nextLine();
                String tel = sc.nextLine();
                String email = sc.nextLine();
                SinhVien sv = new SinhVien(maSv, name, tel, email);
                mapSV.put(maSv, sv);

            }

            Scanner sc2 = new Scanner(new File("DETAI.in"));
            int soDt = Integer.parseInt(sc2.nextLine());
            for (int i=0; i<soDt; i++){
                String tenGv = sc2.nextLine();
                String  tenDt = sc2.nextLine();
                DeTai dt = new DeTai(tenGv, tenDt);
                dt.setMa();
                dt.chanHoa();
                mapDT.put(dt.getMa(), dt);
            }

            Scanner sc3 = new Scanner(new File("HOIDONG.in"));
            int soHoiDong   = Integer.parseInt(sc3.nextLine());
            for (int i=0; i<soHoiDong; i++){
                String maSV = sc3.next();
                String maDT = sc3.next();
                String maHD = sc3.next();
                System.out.println(maHD);
                SinhVien sv = mapSV.get(maSV);
                DeTai dt = mapDT.get(maDT);
                PhanCong pc = new PhanCong(sv, dt, maHD);
                listHD.add(pc);
                if(sc3.hasNext()){
                    sc3.nextLine();
                }
            }

            for(int i=1 ; i<= listHD.size(); i++){
                AtomicBoolean flag = new AtomicBoolean(false);

                String maHoiDongTruyVan = "HD" + i;
                List<PhanCong> groupHD = new ArrayList<>();
                listHD.forEach(phanCong -> {
                    if(phanCong.getMaHoiDong().equals(maHoiDongTruyVan)){
                        groupHD.add(phanCong);
                        flag.set(true);
                    }
                });
                if(flag.get()){
                    System.out.println("DANH SACH HOI DONG " + i);
                }



                groupHD.forEach(phanCong -> System.out.println(phanCong));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
