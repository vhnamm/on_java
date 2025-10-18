package Bai3;

public class SinhVien {
    private String name;
    private int correct;
    private int submit;

    public SinhVien(String name, int correct, int submit) {
        this.name = name;
        this.correct = correct;
        this.submit = submit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCorrect() {
        return correct;
    }

    public void setCorrect(int correct) {
        this.correct = correct;
    }

    public int getSubmit() {
        return submit;
    }

    public void setSubmit(int submit) {
        this.submit = submit;
    }

    public void chuanHoa(){
        String[] tmp = this.name.toLowerCase().split("\\s+");
        String newName = "";
        for (int i=0; i<tmp.length; i++){
            newName += Character.toUpperCase(tmp[i].charAt(0)) + tmp[i].substring(1) + " ";
        }
        this.name = newName.trim();
    }

    @Override
    public String toString(){
        return this.name + " " + this.correct + " " + this.submit;
    }
}
