import java.util.Scanner;


// PARENT CLASS (KELAS INDUK): Kendaraan

class Kendaraan {

    // ENCAPSULATION 
    private String platNomor;
    protected String merk;
    protected int tahun;
    private double tarifPerHari;
    private boolean tersedia;

    // CONSTRUCTOR
    public Kendaraan(String platNomor, String merk, int tahun, double tarifPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.tahun = tahun;
        this.tarifPerHari = tarifPerHari;
        this.tersedia = true; 
    }

    // --- KELOMPOK GETTER 
    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public int getTahun() {
        return tahun;
    }

    public double getTarifPerHari() {
        return tarifPerHari;
    }

    // SETTER DENGAN VALIDASI 
    public void setTarifPerHari(double tarifPerHari) {
        if (tarifPerHari > 0) {
            this.tarifPerHari = tarifPerHari;
        } else {
            System.out.println("[Error] Tarif sewa harus lebih dari 0!");
        }
    }

    // Getter & Setter 
    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // FUNGSI HITUNG BIAYA DASAR
    public double hitungBiayaSewa(int lamaHari) {
        return this.tarifPerHari * lamaHari;
    }

    // FUNGSI TRANSAKSI PENYEWAAN
    public void prosesSewa(String namaPenyewa, int lamaHari) {
        if (this.tersedia) {
            this.tersedia = false;
            double total = hitungBiayaSewa(lamaHari);
            System.out.println("\n--- STRUK PENYEWAAN ---");
            System.out.println("Penyewa : " + namaPenyewa);
            System.out.println("Unit    : " + this.merk + " (" + this.platNomor + ")");
            System.out.println("Durasi  : " + lamaHari + " hari");
            System.out.println("Total   : Rp " + String.format("%,.0f", total));
            System.out.println("Status  : Berhasil disewa!");
        } else {
            System.out.println("Maaf, unit " + this.merk + " (" + this.platNomor + ") sedang disewa.");
        }
    }

    // FUNGSI PENGEMBALIAN UNIT
    public void kembalikanKendaraan() {
        this.tersedia = true;
        System.out.println("Unit " + this.merk + " (" + this.platNomor + ") telah dikembalikan & siap disewa lagi.");
    }

    // FUNGSI TAMPILKAN INFO UMUM
    public void tampilkanInfo() {
        String status = tersedia ? "Tersedia" : "Sedang Disewa";
        System.out.println("Plat: " + platNomor + " | Merk: " + merk + " (" + tahun + ")"
                + " | Tarif: Rp " + String.format("%,.0f", tarifPerHari) + "/hari | Status: " + status);
    }
}



// CHILD CLASS 1 (KELAS ANAK): Mobil
class Mobil extends Kendaraan {
    private int kapasitasPenumpang; // Ciri khas khusus Mobil yang tidak dimiliki Motor

    // CONSTRUCTOR MOBIL:
    public Mobil(String platNomor, String merk, int tahun, double tarifPerHari, int kapasitasPenumpang) {
        super(platNomor, merk, tahun, tarifPerHari);
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    // Getter & Setter 
    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    public void setKapasitasPenumpang(int kapasitasPenumpang) {
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    // POLYMORPHISM - METHOD OVERLOADING:
    public double hitungBiayaSewa(int lamaHari, boolean pakaiSupir) {
        double biayaDasar = super.hitungBiayaSewa(lamaHari);
        double biayaSupir = pakaiSupir ? (150000 * lamaHari) : 0;
        return biayaDasar + biayaSupir;
    }

    // POLYMORPHISM - METHOD OVERRIDING:
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> Kategori: Mobil | Kapasitas: " + kapasitasPenumpang + " Penumpang");
    }
}



// CHILD CLASS 2 (KELAS ANAK): Motor
class Motor extends Kendaraan {
    private String jenisTransmisi; // Ciri khas khusus Motor (Matic atau Manual)

    // CONSTRUCTOR MOTOR:
    public Motor(String platNomor, String merk, int tahun, double tarifPerHari, String jenisTransmisi) {
        super(platNomor, merk, tahun, tarifPerHari);
        this.jenisTransmisi = jenisTransmisi;
    }

    // Getter & Setter 
    public String getJenisTransmisi() {
        return jenisTransmisi;
    }

    public void setJenisTransmisi(String jenisTransmisi) {
        this.jenisTransmisi = jenisTransmisi;
    }

    // POLYMORPHISM - METHOD OVERLOADING:
    public double hitungBiayaSewa(int lamaHari, int helmTambahan) {
        double biayaDasar = super.hitungBiayaSewa(lamaHari);
        double biayaHelm = helmTambahan * 10000 * lamaHari;
        return biayaDasar + biayaHelm;
    }

    // POLYMORPHISM - METHOD OVERRIDING:
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> Kategori: Motor | Transmisi: " + jenisTransmisi);
    }
}


// MAIN CLASS: SistemRental
public class SistemRental {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        
        Mobil mobil1 = new Mobil("F 1234 AB", "Toyota Avanza", 2023, 350000, 7);
        Motor motor1 = new Motor("F 5678 CD", "Yamaha NMAX", 2024, 120000, "Matic");

        int pilihan;
        
        do {
            System.out.println("\n=== MENU RENTAL KENDARAAN ===");
            System.out.println("1. Lihat Daftar Armada");
            System.out.println("2. Sewa Mobil (" + mobil1.getMerk() + ")");
            System.out.println("3. Sewa Motor (" + motor1.getMerk() + ")");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Ubah Tarif Mobil (Uji Validasi)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-5): ");
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan sisa tombol Enter agar input teks berikutnya tidak terlewat

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- DAFTAR ARMADA ---");
                    mobil1.tampilkanInfo();
                    motor1.tampilkanInfo();
                    break;

                case 2:
                    if (!mobil1.isTersedia()) {
                        System.out.println("Maaf, unit " + mobil1.getMerk() + " (" + mobil1.getPlatNomor() + ") sedang disewa.");
                    } else {
                        System.out.print("Nama Penyewa       : ");
                        String namaMobil = input.nextLine();
                        System.out.print("Lama Sewa (hari)   : ");
                        int hariMobil = input.nextInt();
                        input.nextLine();
                        System.out.print("Pakai Supir? (y/n) : ");
                        boolean pakaiSupir = input.nextLine().equalsIgnoreCase("y");

                        mobil1.prosesSewa(namaMobil, hariMobil);
                        if (pakaiSupir) {
                            // Memanggil method Overloading khusus Mobil
                            double totalSupir = mobil1.hitungBiayaSewa(hariMobil, true);
                            System.out.println("Total + Jasa Supir : Rp " + String.format("%,.0f", totalSupir));
                        }
                    }
                    break;

                case 3:
                    if (!motor1.isTersedia()) {
                        System.out.println("Maaf, unit " + motor1.getMerk() + " (" + motor1.getPlatNomor() + ") sedang disewa.");
                    } else {
                        System.out.print("Nama Penyewa         : ");
                        String namaMotor = input.nextLine();
                        System.out.print("Lama Sewa (hari)     : ");
                        int hariMotor = input.nextInt();
                        System.out.print("Jumlah Helm Tambahan : ");
                        int helm = input.nextInt();
                        input.nextLine();

                        motor1.prosesSewa(namaMotor, hariMotor);
                        if (helm > 0) {
                            // Memanggil method Overloading khusus Motor
                            double totalHelm = motor1.hitungBiayaSewa(hariMotor, helm);
                            System.out.println("Total + " + helm + " Helm Ekstra : Rp " + String.format("%,.0f", totalHelm));
                        }
                    }
                    break;

                case 4:
                    System.out.print("Unit yang dikembalikan (1 = Mobil, 2 = Motor): ");
                    int kembali = input.nextInt();
                    input.nextLine();
                    if (kembali == 1) {
                        mobil1.kembalikanKendaraan();
                    } else if (kembali == 2) {
                        motor1.kembalikanKendaraan();
                    } else {
                        System.out.println("Pilihan unit tidak valid.");
                    }
                    break;

                case 5:
                    // Menguji Encapsulation: coba masukkan angka minus (misal -50000) saat demo
                    System.out.print("Masukkan tarif baru Mobil: Rp ");
                    double tarifBaru = input.nextDouble();
                    input.nextLine();
                    mobil1.setTarifPerHari(tarifBaru);
                    System.out.println("Tarif aktif sekarang: Rp " + String.format("%,.0f", mobil1.getTarifPerHari()));
                    break;

                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }
        } while (pilihan != 0);

        input.close();
    }
}