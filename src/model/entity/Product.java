package model.entity;

public class Product {
    private String maSP;
    private String tenSP;
    private int soLuong;
    private long giaBan;

    public Product(String maSP, String tenSP, int soLuong, long giaBan) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
    }

    public String getMaSP() { return maSP; }
    public void setMaSP(String maSP) { this.maSP = maSP; }
    public String getTenSP() { return tenSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public long getGiaBan() { return giaBan; }
    public void setGiaBan(long giaBan) { this.giaBan = giaBan; }

    @Override
    public String toString() {
        return String.format("%s - %s (%,d VNĐ)", maSP, tenSP, giaBan);
    }
}