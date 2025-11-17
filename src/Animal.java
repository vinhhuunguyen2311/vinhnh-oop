public class Animal {
    private String species;
    private String name;
    private int age;
    private float weight;
    private String color;
    private boolean isWild;
    private String habitat;


    public Animal() {
    }

    public Animal(String name, String species, int age, float weight, String color, boolean isWild, String habitat) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.weight = weight;
        this.color = color;
        this.isWild = isWild;
        this.habitat = habitat;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws Exception {
        if (validateAge(age))
            throw new Exception("Tuoi khong hop le!");
        this.age = age;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isWild() {
        return isWild;
    }

    public void setWild(boolean wild) {
        isWild = wild;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }


    public boolean validateAge(int age) {
        return true;
    }

    public void xuatThongTin() {
        System.out.println("------------");
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight);
        System.out.println("Color: " + color);
        System.out.println("Wild: " + isWild);
        System.out.println("Habitat: " + habitat);

    }
}

