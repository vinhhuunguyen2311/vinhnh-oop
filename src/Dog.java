public class Dog extends Animal {
    // class Dog là class con của class Animal
    // class con sẽ có đầy đủ các attribute của class cha
    private boolean isLoyal;
    private String barkVolums;

    public Dog() {
        super(); // kế thừa lớp cha Animal
    }

    public Dog(boolean isLoyal, String barkVolums) {
        this.isLoyal = isLoyal;
        this.barkVolums = barkVolums;
    }

    public Dog(String name, String species, int age, float weight, String color, boolean isWild, String habitat, boolean isLoyal, String barkVolums) {
        super(name, species, age, weight, color, isWild, habitat);
        this.isLoyal = isLoyal;
        this.barkVolums = barkVolums;
    }

    public boolean isLoyal() {
        return isLoyal;
    }

    public void setLoyal(boolean loyal) {
        isLoyal = loyal;
    }

    public String getBarkVolums() {
        return barkVolums;
    }

    public void setBarkVolums(String barkVolums) {
        this.barkVolums = barkVolums;
    }

    @Override
    public boolean validateAge(int age) {
        return age < 0 || age > 30;
    }

    @Override
    public void xuatThongTin() {
        super.xuatThongTin();
        System.out.println("Loyal: " + isLoyal);
        System.out.println("Bark volums: " + barkVolums);
        System.out.println("------------");
    }

}
