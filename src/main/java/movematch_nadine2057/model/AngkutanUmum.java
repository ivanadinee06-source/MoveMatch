
package movematch_nadine2057.model;

/**
 * Kelas yang merepresentasikan transportasi Angkutan Umum.
 *
 * Kelas ini merupakan turunan dari kelas Transportasi
 * dan menggunakan rumus simulasi untuk menghitung estimasi
 * waktu perjalanan berdasarkan jarak.
 *
 * Biaya simulasi: Rp5.000.
 * Rumus waktu: (jarak x 8) + 10 menit.
 *
 * @author MoveMatch Team
 */
public class AngkutanUmum extends Transportasi {

    /**
     * Membuat objek Angkutan Umum berdasarkan jarak perjalanan.
     *
     * @param jarak jarak perjalanan dalam kilometer
     */
    public AngkutanUmum(double jarak) {
        super(
            "Angkutan Umum",
            5000,
            (jarak * 8) + 10,
            jarak
        );
    }

    /**
     * Menampilkan informasi khusus transportasi Angkutan Umum
     * melalui konsol dengan memanggil metode dari kelas induk.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("\n--- INFORMASI ANGKUTAN UMUM ---");
        super.tampilkanInfo();
    }
}
