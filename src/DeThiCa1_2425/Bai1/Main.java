package DeThiCa1_2425.Bai1;

import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        File f = new File("DATA1.in");
        File f2 = new File("DATA2.in");
        try {
            FileOutputStream fos = new FileOutputStream(f);
            FileOutputStream fos2 = new FileOutputStream(f2);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            ObjectOutputStream oos2 = new ObjectOutputStream(fos2);

            List<Integer> list1 = new ArrayList<>(Arrays.asList(2,2,2,2 ,997, 997, 997, 997, 997, 997, 997, 997, 6, 4, 6, 9, 12 , 60, 7,7, 7 ,7 ,7 ,7 ,7 ,7, 7, 7));
            List<Integer> list2 = new ArrayList<>(Arrays.asList(2,2,2,2, 2, 2, 2, 2, 2, 2,2 ,2 ,2 ,2 ,2, 2, 3, 5 ,997, 997, 997, 7 , 6, 4, 6, 9, 12 , 60, 7,7, 7 ,7 ,7));

            oos.writeObject(list1);
            oos2.writeObject(list2);

            oos.close();
            oos2.close();
            fos.close();
            fos2.close();

            FileInputStream fis= new FileInputStream(f);
            FileInputStream  fis2 = new FileInputStream(f2);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ObjectInputStream ois2 = new ObjectInputStream(fis2);

            List<Integer> l1 =(List<Integer>) ois.readObject();
            List<Integer> l2 = (List<Integer>) ois2.readObject();
            
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }catch (IOException ioe){
            throw new RuntimeException(ioe);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
