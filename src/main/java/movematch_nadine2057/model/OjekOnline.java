
package movematch_nadine2057.model;

/**
 * Kelas yang merepresentasikan transportasi Ojek Online.
 *
 * Kelas ini merupakan turunan dari kelas Transportasi
 * dan menggunakan rumus simulasi untuk menghitung biaya
 * serta estimasi waktu perjalanan berdasarkan jarak.
 *
 * Rumus biaya: Rp10.000 + (jarak x Rp2.500).
 * Rumus waktu: (jarak x 4) + 5 menit.
 *
 * @author MoveMatch Team
 */
public class OjekOnline extends Transportasi {

    /**
     * Membuat objek Ojek Online berdasarkan jarak perjalanan.
     *
     * @param jarak jarak perjalanan dalam kilometer
     */
    public OjekOnline(double jarak) {
        super(
            "Ojek Online",
            10000 + (jarak * 2500),
            (jarak * 4) + 5,
            jarak
        );
    }

    /**
     * Menampilkan informasi khusus transportasi Ojek Online
     * melalui konsol dengan memanggil metode dari kelas induk.
     */
    @Override
    public void tampilkanInfo() {
        System.out.println("\n--- INFORMASI OJEK ONLINE ---");
        super.tampilkanInfo();
    }
}
