package latihan.pert.pkg2;

import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        
        //input
        System.out.println("Masukan jumlah uang: ");
        int uang = myObj.nextInt();
        System.out.println("Apakah hari ini hujan? (true/false)");
        boolean hujan = myObj.nextBoolean();
        
        //proses
        boolean beliGorengan = (uang > 5000) && (!hujan);
        
        //output
        System.out.println("Keputusan membeli gorengan: " + beliGorengan);
    }
    
}
