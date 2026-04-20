import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    BaiHatService service = new BaiHatService();

    @Test
    void testAddThanhCong() {
        BaiHat bh = new BaiHat("BH01", "Hello", "Adele", 3.5f, "Pop");
        assertTrue(service.addBaiHat(bh));
    }

    @Test
    void testThoiLuongBienDuoi() {
        BaiHat bh = new BaiHat("BH02", "Min", "Singer", 2.0f, "Rock");
        assertTrue(service.addBaiHat(bh));
    }

    @Test
    void testThoiLuongBienTren() {
        BaiHat bh = new BaiHat("BH03", "Max", "Singer", 5.99f, "Jazz");
        assertTrue(service.addBaiHat(bh));
    }

    @Test
    void testThoiLuongNgoaiLeThap() {
        BaiHat bh = new BaiHat("BH04", "Short", "Singer", 1.59f, "EDM");
        assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(bh));
    }

    @Test
    void testTruongTrong() {
        BaiHat bh = new BaiHat("", "", "Singer", 3.0f, "Pop");
        assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(bh));
    }
}