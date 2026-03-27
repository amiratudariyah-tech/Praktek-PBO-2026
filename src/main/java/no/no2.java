/*
Program : Penjumlahan.Java
Pembuat : Amiratu Dariyah
Tanggal : 09 Maret 2026
Deskripsi : Perulangan
 */
import java.util.Scanner;
public class no2 {

 
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int angka;
        int i;
        int jumlah;
        jumlah=1;
        
            System.out.println("Masukkan nilai angka = ");
            angka=in.nextInt();
            for(i=1;i<=angka;i++)
            {
                jumlah=jumlah*i;
            }
        System.out.println("\tHasil Faktorial = "+jumlah);
    }
    
}
