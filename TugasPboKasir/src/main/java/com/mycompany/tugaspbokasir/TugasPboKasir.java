import java.util.Scanner;

public class TugasPboKasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaBarang = "";
        int harga = 0, jumlah, total;
        double diskon = 0, totalBayar = 0;
        int bayar;
        char lanjut = 'y'; 

        System.out.println("=== Program Kasir Sederhana ===");

        do {
            System.out.println("\n=== Menu Barang ===");
            System.out.println("1. Pensil    - Rp 3.000");
            System.out.println("2. Buku      - Rp 10.000");
            System.out.println("3. Penghapus - Rp 2.000");
            System.out.println("4. Penggaris - Rp 5.000");
            System.out.println("5. Pulpen    - Rp 4.000");
            System.out.print("Pilih barang (1-5): ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    namaBarang = "Pensil";
                    harga = 3000;
                    break;
                case 2:
                    namaBarang = "Buku";
                    harga = 10000;
                    break;
                case 3:
                    namaBarang = "Penghapus";
                    harga = 2000;
                    break;
                case 4:
                    namaBarang = "Penggaris";
                    harga = 5000;
                    break;
                case 5:
                    namaBarang = "Pulpen";
                    harga = 4000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    continue;
            }

            System.out.print("Masukkan jumlah barang: ");
            jumlah = input.nextInt();

            total = harga * jumlah;
            totalBayar += total;

            System.out.println("Subtotal untuk " + namaBarang + ": Rp " + total);

            System.out.print("Apakah ingin belanja lagi? (y/t): ");
            lanjut = input.next().charAt(0);

        } while (lanjut == 'y' || lanjut == 'Y');

    
        if (totalBayar >= 100000) {
            diskon = 0.10; 
        } else if (totalBayar >= 50000) {
            diskon = 0.05; 
        }

        double totalAkhir = totalBayar - (totalBayar * diskon);

        
        System.out.println("\n=== Struk Pembayaran ===");
        System.out.println("Total Belanja : Rp " + totalBayar);
        System.out.println("Diskon        : " + (diskon * 100) + "%");
        System.out.println("Total Bayar   : Rp " + totalAkhir);
        System.out.println("===============================");
        System.out.print("Masukkan uang pembayaran: ");
        bayar = input.nextInt();
        System.out.println("Kembalian     : Rp " + (bayar - totalAkhir));
        System.out.println("=== Terima Kasih Telah Berbelanja! ===");

        input.close();
    }
}
