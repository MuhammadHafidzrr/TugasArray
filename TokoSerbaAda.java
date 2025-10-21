/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tokoserbaada;

/**
 *
 * @author asus
 */
import java.util.Scanner;

public class TokoSerbaAda {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("TOKO SERBA ADA");
        System.out.println("*****************");

        System.out.print("Masukkan Item Barang : ");
        int jumlahData = scanner.nextInt();
        scanner.nextLine(); 

        String[] kodeBarang = new String[jumlahData];
        String[] namaBarang = new String[jumlahData];
        int[] harga = new int[jumlahData];
        int[] jumlahBeli = new int[jumlahData];
        long[] jumlahBayar = new long[jumlahData];
        long totalBayar = 0;

        for (int i = 0; i < jumlahData; i++) {
            System.out.println("Data ke " + (i + 1));
            System.out.print("Masukkan Kode      : ");
            kodeBarang[i] = scanner.nextLine();
            
            System.out.print("Masukkan jumlah Beli : ");
            jumlahBeli[i] = scanner.nextInt();
            scanner.nextLine();

            switch (kodeBarang[i]) {
                case "a001":
                    namaBarang[i] = "Buku";
                    harga[i] = 3000;
                    break;
                case "a002":
                    namaBarang[i] = "Pensil";
                    harga[i] = 4000;
                    break;
                case "a003":
                    namaBarang[i] = "Pulpen";
                    harga[i] = 5000;
                    break;
                default:
                    namaBarang[i] = "N/A";
                    harga[i] = 0;
                    break;
            }

            jumlahBayar[i] = (long) harga[i] * jumlahBeli[i];
 
            totalBayar += jumlahBayar[i];
        }

        System.out.println("\nTOKO SERBA ADA");
        System.out.println("*********************************************************************");
        System.out.printf("%-5s %-12s %-12s %-10s %-12s %-12s\n", 
            "No", "Kode Barang", "Nama Barang", "Harga", "Jumlah Beli", "Jumlah Bayar");
        System.out.println("=====================================================================");

        for (int i = 0; i < jumlahData; i++) {
            System.out.printf("%-5d %-12s %-12s %-10d %-12d %-12d\n",
                (i + 1), kodeBarang[i], namaBarang[i], harga[i], jumlahBeli[i], jumlahBayar[i]);
        }
        
        System.out.println("=====================================================================");
        System.out.printf("Total Bayar \t\t\t\t\t\t %d\n", totalBayar);
        System.out.println("=====================================================================");

        scanner.close();
    }
}
