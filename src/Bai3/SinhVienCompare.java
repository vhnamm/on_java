package Bai3;

import java.util.Comparator;

public class SinhVienCompare implements Comparator<SinhVien> {
    @Override
    public int compare(SinhVien a, SinhVien b){
        int correct = Integer.compare(b.getCorrect(), a.getCorrect());
        if(correct == 0){
            if(a.getSubmit() == b.getSubmit()){
                return a.getName().compareTo(b.getName());

            }else{
                return a.getSubmit() - b.getSubmit();
            }
        }
        return correct;
    }
}
