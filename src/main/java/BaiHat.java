public class BaiHat {
    private String ma;
    private String ten;
    private String tenCaSi;
    private float thoiLuong;
    private String theLoai;

    public BaiHat(String ma, String ten, String tenCaSi, float thoiLuong, String theLoai) {
        this.ma = ma;
        this.ten = ten;
        this.tenCaSi = tenCaSi;
        this.thoiLuong = thoiLuong;
        this.theLoai = theLoai;
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public float getThoiLuong() { return thoiLuong; }
}