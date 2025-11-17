public class NhanVat {
    private String tenNV;
    private int hp;
    private int mp;
    private int level;

    public NhanVat() {
    }

    public NhanVat(String tenNV, int hp, int mp, int level) {
        this.tenNV = tenNV;
        this.hp = hp;
        this.mp = mp;
        this.level = level;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    public void nhanST(int damage){
        hp-= damage;
        System.out.println(tenNV + " nhan "+ damage + " sat thuong, HP con lai "+hp);
    }
    public void tangLV(){
        level++;
        hp+=50;
        mp+=30;
        System.out.println(tenNV + " len cap: "+level);

    }
    public void hoiHP(){
        hp+=50;
        System.out.println(tenNV + " hoi "+hp);
    }
    public void dungKN(String tenKN){
        System.out.println(tenNV+" su dung "+tenKN);
    }
}
