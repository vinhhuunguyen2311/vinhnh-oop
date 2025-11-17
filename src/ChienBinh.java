public class ChienBinh extends NhanVat{
    private int str;

    public ChienBinh(int str) {
        this.str = str;
    }

    public ChienBinh(String tenNV, int hp, int mp, int level, int str) {
        super(tenNV, hp, mp, level);
        this.str = str;
    }

    @Override
    public void tangLV() {
        super.tangLV();
        str+= 20;
        System.out.println("SUc manh tang "+ str);

    }
    public void chemManh(NhanVat doiThu){
        String name = this.getTenNV();
        System.out.println(name+" dung ky nang chem manh.");
        int damage = str*2;
        doiThu.nhanST(damage);

    }


}
