import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> danhSach = new ArrayList<>();

    public boolean addBaiHat(BaiHat bh) {

        if (bh.getMa().isEmpty() || bh.getTen().isEmpty()) {
            throw new IllegalArgumentException("Không được để trống trường dữ liệu");
        }


        if (bh.getThoiLuong() < 2.0f || bh.getThoiLuong() >= 6.0f) {
            throw new IllegalArgumentException("Thời lượng phải từ 2:00 đến 5:59");
        }

        return danhSach.add(bh);
    }
}