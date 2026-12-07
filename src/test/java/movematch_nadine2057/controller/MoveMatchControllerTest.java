
package movematch_nadine2057.controller;

import movematch_nadine2057.model.Transportasi;
import movematch_nadine2057.model.OjekOnline;
import movematch_nadine2057.model.AngkutanUmum;
import movematch_nadine2057.model.KendaraanPribadi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MoveMatchControllerTest {

    private final MoveMatchController controller =
            new MoveMatchController();

    @Test
    public void testBuatPerbandingan() {

        Transportasi[] daftar =
                controller.buatPerbandingan(5);

        assertEquals(3, daftar.length);

        assertInstanceOf(OjekOnline.class, daftar[0]);
        assertInstanceOf(AngkutanUmum.class, daftar[1]);
        assertInstanceOf(KendaraanPribadi.class, daftar[2]);
    }

    @Test
    public void testPerhitunganBiayaTransportasi() {

        double jarak = 5;

        Transportasi ojek = new OjekOnline(jarak);
        Transportasi angkutan = new AngkutanUmum(jarak);
        Transportasi pribadi = new KendaraanPribadi(jarak);

        assertEquals(22500, ojek.getBiaya(), 0.001);
        assertEquals(5000, angkutan.getBiaya(), 0.001);
        assertEquals(5000, pribadi.getBiaya(), 0.001);
    }

    @Test
    public void testPerhitunganWaktuTransportasi() {

        double jarak = 5;

        Transportasi ojek = new OjekOnline(jarak);
        Transportasi angkutan = new AngkutanUmum(jarak);
        Transportasi pribadi = new KendaraanPribadi(jarak);

        assertEquals(25, ojek.getWaktu(), 0.001);
        assertEquals(50, angkutan.getWaktu(), 0.001);
        assertEquals(20, pribadi.getWaktu(), 0.001);
    }

    @Test
    public void testRekomendasiBiayaTermurah() {

        Transportasi[] daftar =
                controller.buatPerbandingan(5);

        Transportasi hasil =
                controller.pilihRekomendasi(
                        daftar,
                        "Biaya Termurah"
                );

        assertSame(daftar[1], hasil);
        assertEquals("Angkutan Umum", hasil.getNama());
    }

    @Test
    public void testRekomendasiWaktuTercepat() {

        Transportasi[] daftar =
                controller.buatPerbandingan(5);

        Transportasi hasil =
                controller.pilihRekomendasi(
                        daftar,
                        "Waktu Tercepat"
                );

        assertSame(daftar[2], hasil);
        assertEquals("Kendaraan Pribadi", hasil.getNama());
    }

    @Test
    public void testDaftarTransportasiKosong() {

        assertThrows(
                IllegalArgumentException.class,
                () -> controller.pilihRekomendasi(
                        new Transportasi[0],
                        "Biaya Termurah"
                )
        );
    }

    @Test
    public void testDaftarTransportasiNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> controller.pilihRekomendasi(
                        null,
                        "Biaya Termurah"
                )
        );
    }

    @Test
    public void testPrioritasTidakValid() {

        Transportasi[] daftar =
                controller.buatPerbandingan(5);

        assertThrows(
                IllegalArgumentException.class,
                () -> controller.pilihRekomendasi(
                        daftar,
                        "Paling Nyaman"
                )
        );
    }
}
