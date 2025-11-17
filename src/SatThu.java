public class SatThu extends NhanVat{
private int speed;

    public SatThu(int speed) {
        this.speed = speed;
    }

    public SatThu(String tenNV, int hp, int mp, int level, int speed) {
        super(tenNV, hp, mp, level);
        this.speed = speed;
    }
    public void amSat(NhanVat nhanVat){
        String ten = this.getTenNV();
        System.out.println(ten +" dung ky nang am sat");
        int damage = speed*2;
        nhanVat.nhanST(damage);
    }
}
