package uts;
import java.util.Scanner;

/**
 * NAMA  : Rio Nugraha Putra
 * NIM   : 24552011060
 * KELAS : TIF RP 24E CNS
 * TEMA  : Sistem Persediaan Gudang
 */
public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ItemBarang router = new ItemBarang("NET-001", "Router Mikrotik RB750Gr3", 15);
        
        boolean jalanTerus = true; // Ini kunci biar program nggak langsung mati

        while (jalanTerus) {
            System.out.println("\n=== WAREHOUSE MANAGEMENT SYSTEM ===");
            System.out.println("1. Masuk (Tambah Stok)");
            System.out.println("2. Keluar (Kirim Barang)");
            System.out.println("3. Info Stok");
            System.out.println("0. Keluar Program");
            System.out.print("> Pilih menu (0-3): ");
            
            int pilihan = scanner.nextInt();
            
            // Kalau user pilih 0, program dihentikan
            if (pilihan == 0) {
                System.out.println("\n[SYSTEM] Mematikan program. Terima kasih!");
                jalanTerus = false;
                continue; // Langsung lompat ke akhir loop
            }

            InventoryAction action = ActionFactory.createAction(pilihan);

            if (action != null) {
                int qty = 0;
                
                // Kalau pilihannya 1 atau 2, baru sistem minta input jumlah barang
                if (pilihan == 1 || pilihan == 2) {
                    System.out.print("> Masukkan jumlah: ");
                    qty = scanner.nextInt();
                }
                
                System.out.println("\n-----------------------------------");
                action.execute(router, qty);
                System.out.println("-----------------------------------");
                
            } else {
                System.out.println("\n[ERROR] Pilihan nggak valid. Silakan pilih 0 sampai 3.");
            }
        }
        
        scanner.close();
    }
}