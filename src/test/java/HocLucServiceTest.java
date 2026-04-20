import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HocLucServiceTest {
    HocLucService service = new HocLucService();

    @Test
    void testXuatSac() {
        assertEquals("Xuất sắc", service.xepLoai(9.0));
    }

    @Test
    void testGioi() {
        assertEquals("Giỏi", service.xepLoai(8.9));
        assertEquals("Giỏi", service.xepLoai(7.0));
    }

    @Test
    void testTrungBinh() {
        assertEquals("Trung bình", service.xepLoai(5.0));
    }

    @Test
    void testYeu() {
        assertEquals("Yếu", service.xepLoai(4.9));
    }
}