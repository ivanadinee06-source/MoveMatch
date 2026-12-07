
package movematch_nadine2057.model;

/**
 * Kelas induk yang merepresentasikan jenis transportasi
 * dalam sistem rekomendasi perjalanan MoveMatch.
 *
 * Kelas ini menyimpan informasi nama transportasi,
 * biaya simulasi, estimasi waktu, dan jarak perjalanan.
 *
 * @author MoveMatch Team
 */
public class Transportasi {

    private String nama;
    private double biaya;
    private double waktu;
    private double jarak;

    /**
     * Membuat objek transportasi dengan informasi perjalanan.
     *
     * @param nama nama jenis transportasi
     * @param biaya biaya simulasi perjalanan
     * @param waktu estimasi waktu perjalanan dalam menit
     * @param jarak jarak perjalanan dalam kilometer
     */
    public Transportasi(String nama, double biaya,
                        double waktu, double jarak) {
        this.nama = nama;
        setBiaya(biaya);
        setWaktu(waktu);
        setJarak(jarak);
    }

    /**
     * Mengambil nama jenis transportasi.
     *
     * @return nama transportasi
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengambil biaya simulasi perjalanan.
     *
     * @return biaya perjalanan
     */
    public double getBiaya() {
        return biaya;
    }

    /**
     * Mengambil estimasi waktu perjalanan.
     *
     * @return waktu perjalanan dalam menit
     */
    public double getWaktu() {
        return waktu;
    }

    /**
     * Mengambil jarak perjalanan.
     *
     * @return jarak perjalanan dalam kilometer
     */
    public double getJarak() {
        return jarak;
    }

    /**
     * Mengubah nama jenis transportasi.
     *
     * @param nama nama transportasi yang baru
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * Mengubah biaya simulasi perjalanan.
     * Nilai hanya diperbarui jika biaya tidak negatif.
     *
     * @param biaya biaya perjalanan yang baru
     */
    public void setBiaya(double biaya) {
        if (biaya >= 0) {
            this.biaya = biaya;
        }
    }

    /**
     * Mengubah estimasi waktu perjalanan.
     * Nilai hanya diperbarui jika waktu tidak negatif.
     *
     * @param waktu estimasi waktu yang baru dalam menit
     */
    public void setWaktu(double waktu) {
        if (waktu >= 0) {
            this.waktu = waktu;
        }
    }

    /**
     * Mengubah jarak perjalanan.
     * Nilai hanya diperbarui jika jarak tidak negatif.
     *
     * @param jarak jarak perjalanan yang baru dalam kilometer
     */
    public void setJarak(double jarak) {
        if (jarak >= 0) {
            this.jarak = jarak;
        }
    }

    /**
     * Menampilkan informasi transportasi ke konsol,
     * meliputi nama, biaya simulasi, estimasi waktu,
     * dan jarak perjalanan.
     */
    public void tampilkanInfo() {
        System.out.println("Jenis Transportasi : " + nama);
        System.out.printf("Biaya Simulasi     : Rp%.0f%n", biaya);
        System.out.printf("Waktu Simulasi     : %.1f menit%n", waktu);
        System.out.printf("Jarak              : %.1f km%n", jarak);
    }
}
