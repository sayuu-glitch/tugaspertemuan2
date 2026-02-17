package latihan.pert.pkg2;

import java.util.Scanner;
        
public class Soal1 {
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        
        //input
        System.out.println("Masukan nilai a: ");
        int a = myObj.nextInt();
        System.out.println("Masukan nilai b: ");
        int b = myObj.nextInt();
        System.out.println("Masukan nilai c: ");
        int c = myObj.nextInt();
        
        //proses
        int penjumlahan = a + b + c;
        int pengurangan = a - b - c;
        int perkalian = a * b * c;
        int pembagian = a / b / c;
        
        //output
        System.out.println("Hasil penjumlahan: " + penjumlahan);
        System.out.println("Hasil engurangan : " + pengurangan);
        System.out.println("Hasil perkalian: " + perkalian);
        System.out.println("Hasil pembagian: "+ pembagian);
             
    }
    
}
