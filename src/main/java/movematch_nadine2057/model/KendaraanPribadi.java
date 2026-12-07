
package movematch_nadine2057.model;

/**
 * Kelas yang merepresentasikan transportasi Kendaraan Pribadi.
 *
 * Kelas ini merupakan turunan dari kelas Transportasi
 * dan menggunakan rumus simulasi untuk menghitung biaya
 * serta estimasi waktu perjalanan berdasarkan jarak.
 *
 * Rumus biaya: jarak x Rp1.000.
 * Rumus waktu: (jarak x 3) + 5 menit.
 *
 * @author MoveMatch Team
 */
public class KendaraanPribadi extends Transportasi {

    /**
     * Membuat objek Kendaraan Pribadi berdasarkan jarak perjalanan.
     *
     * @param jarak jarak perjalanan dalam kilometer
     */
    public KendaraanPribadi(double jarak) {
        super(
            "Kendaraan Pribadi",
            jarak * 1000,
            (jarak * 3) + 5,
            jarak
        );
    }

    /**
     * Menampilkan informasi khusus transportasi Kendaraan Pribadi
     * melalui konsol dengan memanggil metode dari kelas induk.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("\n--- INFORMASI KENDARAAN PRIBADI ---");
        super.tampilkanInfo();
    }
}
