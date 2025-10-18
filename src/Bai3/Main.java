package Bai3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            List<SinhVien> list = new ArrayList<>();

            Scanner sc = new Scanner(new File("LUYENTAP.in"));
            int n = Integer.parseInt(sc.nextLine());
            for(int i = 0; i<n ; i++){
                String name = sc.nextLine();
                int correct = Integer.parseInt(sc.next());
                int submit = Integer.parseInt(sc.next());

                if(sc.hasNext())
                    sc.nextLine();
                SinhVien sv = new SinhVien(name, correct, submit);

                sv.chuanHoa();
                list.add(sv);

            }

            Collections.sort(list, new SinhVienCompare());
            list.forEach(sv -> System.out.println(sv.toString()));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
