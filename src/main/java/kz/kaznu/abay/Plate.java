package kz.kaznu.abay;

public class Plate {
    private final int maxFood = 15;
    private int currentFood;

    public int createPlate() { //метод по созданию тарелки
        currentFood = maxFood;
        System.out.println("Тарелка заполнилась полностью, объем еды равен " + maxFood + "гр");
        return currentFood;
    }

    public void addFood() { //Метод по добавлению еды
        if (currentFood >= maxFood) {
            System.out.println("Тарелка уже полная");
        } else {
            currentFood = Math.min(currentFood + 5, maxFood); //Math.min - встроенный метод возвращающий минимальное значение из двух. Используется чтобы не превысить максимальное количество еды.
            System.out.println("Добавили еды. Теперь в тарелке: " + currentFood + " гр");
        }
    }

    public boolean decreaseAmount(int amount) { //Булевой Метод по отниманию еды
        if (currentFood >= amount) {
            currentFood -= amount;
            return true;
        }
        return false;
    }

    public boolean decreaseAmount() {
        return decreaseAmount(5); // Пишем метод второй раз для перегрузки (Чтобы каждый раз при его выводе отнималось -5 гр еды)
    }

    public int getCurrentFood() {
        return currentFood;
    } //геттер для вывода еды
}
