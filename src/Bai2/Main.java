package Bai2;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("DATA.in"));
            BigInteger sum =  BigInteger.ZERO;
            BigInteger mul = BigInteger.ONE;
            while (sc.hasNext()){
                String token = sc.next();
                BigInteger number = new BigInteger(token);
                sum = sum.add(number);
                mul = mul.multiply(number);
            }
            System.out.println(sum);
            System.out.println(mul);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
