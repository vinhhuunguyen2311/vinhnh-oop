//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        Dog d = new Dog();
        d.setName("Bergie");
        d.setAge(25);
        d.setColor("black");


//        d.name= "Bergie";
//        d.age= 10;
//        d.isLoyal= true;
//        d.barkVolums = "aaaaa";
//        System.out.println(d.name);
//        System.out.println(d.age);
//        System.out.println(d.isLoyal);
  //      d.xuatThongTin();
        // ------------------------------game doi khang---------------------
        ChienBinh c1 = new ChienBinh("Jinwoo",150,150, 10, 15);
        ChienBinh c2 = new ChienBinh("Cain",100, 100,5,5);
//      c1.chemManh(c2);
        c2.chemManh(c1);
        SatThu s1 = new SatThu(40);
        s1.amSat(c2);  }
}
