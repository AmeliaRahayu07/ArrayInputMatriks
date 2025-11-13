import java.util.Scanner;

public class ArrayInputMatriks {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       System.out.print("Masukkan jumlah baris: ");
       int baris = input.nextInt();
       System.out.print("Masukkan jumlah kolom: ");
       int kolom = input.nextInt();

       int[][] A = new int[baris][kolom];
       int[][] B = new int[baris][kolom];
       int[][] C = new int[baris][kolom];

       System.out.println("Masukkan elemen matriks A:");
       for (int i = 0; i < baris; i++) {
        for (int j = 0; j < kolom; j++) {
            System.out.println("A[" + i + "][" + j + "] = ");
            A[i][j] = input.nextInt();
        }
       } 

       System.out.println("Masukkan elemen matriks B:");
       for (int i = 0; i < baris; i++) {
        for (int j = 0; j < kolom; j++) {
            System.out.println("B[" + i + "][" + j + "] = ");
            B[i][j] = input.nextInt();
        }
       } 

       // Proses Penjumlahan
       for (int i = 0; i < baris; i++) {
        for (int j = 0; j < kolom; j++) {
            C[i][i] = A [i][i] + B[i][i];
        }
       }

       System.out.println("\nHasil penjumlahan matriks A : B:");
       for (int i = 0; i < baris; i++) {
        for (int j =  0; j < kolom; j++ ) {
            System.out.println(C[i][j] + " ");
        }
        System.out.println();
       }








    }
}
