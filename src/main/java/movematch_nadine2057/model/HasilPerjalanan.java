
package movematch_nadine2057.model;

/**
 * Kelas yang menyimpan dan mengelola hasil rekomendasi perjalanan.
 *
 * Kelas ini menyimpan informasi lokasi asal, lokasi tujuan,
 * prioritas perjalanan, serta transportasi yang direkomendasikan
 * oleh sistem MoveMatch.
 *
 * @author MoveMatch Team
 */
public class HasilPerjalanan {

    private String asal;
    private String tujuan;
    private String prioritas;
    private Transportasi transportasi;

    /**
     * Membuat objek hasil perjalanan berdasarkan informasi
     * lokasi, prioritas, dan transportasi yang dipilih.
     *
     * @param asal lokasi keberangkatan pengguna
     * @param tujuan lokasi tujuan pengguna
     * @param prioritas prioritas rekomendasi perjalanan
     * @param transportasi objek transportasi yang direkomendasikan
     */
    public HasilPerjalanan(String asal, String tujuan,
                           String prioritas,
                           Transportasi transportasi) {
        this.asal = asal;
        this.tujuan = tujuan;
        this.prioritas = prioritas;
        this.transportasi = transportasi;
    }

    /**
     * Mengambil lokasi asal perjalanan.
     *
     * @return lokasi asal perjalanan
     */
    public String getAsal() {
        return asal;
    }

    /**
     * Mengambil lokasi tujuan perjalanan.
     *
     * @return lokasi tujuan perjalanan
     */
    public String getTujuan() {
        return tujuan;
    }

    /**
     * Mengambil prioritas rekomendasi perjalanan.
     *
     * @return prioritas rekomendasi perjalanan
     */
    public String getPrioritas() {
        return prioritas;
    }

    /**
     * Mengambil objek transportasi yang direkomendasikan.
     *
     * @return objek transportasi hasil rekomendasi
     */
    public Transportasi getTransportasi() {
        return transportasi;
    }

    /**
     * Mengubah lokasi asal perjalanan.
     *
     * @param asal lokasi asal yang baru
     */
    public void setAsal(String asal) {
        this.asal = asal;
    }

    /**
     * Mengubah lokasi tujuan perjalanan.
     *
     * @param tujuan lokasi tujuan yang baru
     */
    public void setTujuan(String tujuan) {
        this.tujuan = tujuan;
    }

    /**
     * Mengubah prioritas rekomendasi perjalanan.
     *
     * @param prioritas prioritas rekomendasi yang baru
     */
    public void setPrioritas(String prioritas) {
        this.prioritas = prioritas;
    }

    /**
     * Mengubah objek transportasi yang direkomendasikan.
     *
     * @param transportasi objek transportasi yang baru
     */
    public void setTransportasi(Transportasi transportasi) {
        this.transportasi = transportasi;
    }

    /**
     * Menampilkan hasil rekomendasi perjalanan MoveMatch
     * melalui konsol, termasuk lokasi asal, lokasi tujuan,
     * prioritas, dan informasi transportasi yang direkomendasikan.
     */
    public void tampilkanHasil() {
        System.out.println("\n==================================");
        System.out.println("       HASIL REKOMENDASI MOVEMATCH");
        System.out.println("==================================");

        System.out.println("Lokasi Asal : " + asal);
        System.out.println("Lokasi Tujuan : " + tujuan);
        System.out.println("Prioritas : " + prioritas);

        System.out.println("\nTransportasi yang direkomendasikan:");

        transportasi.tampilkanInfo();

        System.out.println("\n==================================");
    }
}
