package kz.kaznu.abay;

public class Cat {
    private String name;
    private int appetite;
    private boolean satiety;

    public Cat(String name, int appetite) {
        this.name = name;
        this.appetite = appetite;
        this.satiety = false;
    }

    public void catAte(Plate plate) {
        if (plate.decreaseAmount(appetite)) {
            satiety = true;
            System.out.println(name + " покушал");
            System.out.println("Осталось " + plate.getCurrentFood() + " гр");
        } else {
            satiety = false;
            System.out.println(name + " голоден");
            System.out.println("В тарелке недостаточно еды для " + name);
        }
        System.out.println();
    }

    public String getName() {
        return name;
    }

    public boolean isSatiety() {
        return satiety;
    }
}
