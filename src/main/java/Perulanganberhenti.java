/*
Program : Penjumlahan.Java
Pembuat : Amiratu Dariyah
Tanggal : 09 Maret 2026
Deskripsi : Perulangan
 */
import java.util.Scanner;
public class Perulanganberhenti {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int angka;
    int jumlah;
    jumlah=0;
    
    do{
        System.out.println("Masukkan angka =");
        angka = input.nextInt();
        jumlah++;
         }while(angka>0);
     System.out.println("jumlah angka yg di input = "+jumlah);
    }

    
}
