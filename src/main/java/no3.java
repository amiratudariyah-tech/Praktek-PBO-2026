/*
Program : Perulangan.Java
Pembuat : Amiratu Dariyah
Tanggal : 09 Maret 2026
Deskripsi : Perulangan
 */
import java.util.Scanner;
public class no3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        
        System.out.print("Masukkan nilai = ");
        n=input.nextInt();
        
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    
}
