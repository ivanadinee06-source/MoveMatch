
package movematch_nadine2057.controller;

import movematch_nadine2057.model.AngkutanUmum;
import movematch_nadine2057.model.KendaraanPribadi;
import movematch_nadine2057.model.OjekOnline;
import movematch_nadine2057.model.Transportasi;

/**
 * Kelas controller yang mengatur proses perbandingan
 * dan pemilihan rekomendasi transportasi pada aplikasi MoveMatch.
 *
 * Kelas ini menghubungkan data transportasi dari package model
 * dengan proses pengambilan keputusan berdasarkan prioritas
 * biaya termurah atau waktu tercepat.
 *
 * @author MoveMatch Team
 */
public class MoveMatchController {

    /**
     * Membuat objek controller untuk mengelola proses
     * perbandingan dan rekomendasi transportasi.
     */
    public MoveMatchController() {
    }

    /**
     * Membuat daftar objek transportasi berdasarkan jarak perjalanan.
     *
     * Daftar transportasi yang dibuat meliputi Ojek Online,
     * Angkutan Umum, dan Kendaraan Pribadi.
     *
     * @param jarak jarak perjalanan dalam kilometer
     * @return array berisi objek transportasi untuk dibandingkan
     */
    public Transportasi[] buatPerbandingan(double jarak) {
        return new Transportasi[] {
            new OjekOnline(jarak),
            new AngkutanUmum(jarak),
            new KendaraanPribadi(jarak)
        };
    }

    /**
     * Memilih transportasi terbaik berdasarkan prioritas pengguna.
     *
     * Jika prioritas adalah "Biaya Termurah", sistem memilih
     * transportasi dengan biaya paling rendah.
     *
     * Jika prioritas adalah "Waktu Tercepat", sistem memilih
     * transportasi dengan estimasi waktu paling singkat.
     *
     * Metode akan menghasilkan IllegalArgumentException jika
     * daftar transportasi kosong, null, atau prioritas tidak valid.
     *
     * @param daftarTransportasi array objek transportasi yang dibandingkan
     * @param prioritas kriteria pemilihan transportasi
     * @return objek transportasi yang direkomendasikan
     * @throws IllegalArgumentException jika daftar transportasi
     * tidak tersedia atau prioritas tidak valid
     */
    public Transportasi pilihRekomendasi(
            Transportasi[] daftarTransportasi,
            String prioritas) {

        if (daftarTransportasi == null
                || daftarTransportasi.length == 0) {
            throw new IllegalArgumentException(
                    "Daftar transportasi tidak tersedia."
            );
        }

        Transportasi rekomendasi = daftarTransportasi[0];

        if ("Biaya Termurah".equals(prioritas)) {

            for (int i = 1; i < daftarTransportasi.length; i++) {
                if (daftarTransportasi[i].getBiaya()
                        < rekomendasi.getBiaya()) {
                    rekomendasi = daftarTransportasi[i];
                }
            }

        } else if ("Waktu Tercepat".equals(prioritas)) {

            for (int i = 1; i < daftarTransportasi.length; i++) {
                if (daftarTransportasi[i].getWaktu()
                        < rekomendasi.getWaktu()) {
                    rekomendasi = daftarTransportasi[i];
                }
            }

        } else {
            throw new IllegalArgumentException(
                    "Prioritas rekomendasi tidak valid."
            );
        }

        return rekomendasi;
    }
}
