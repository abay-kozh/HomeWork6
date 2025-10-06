package kz.kaznu.abay;

public class MainApp {
    public static void main(String[] args) {
        Plate plt  = new Plate();
        Cat[] cats = new Cat[3]; //Создаем массив из котов

        cats[0] = new Cat("Мурат", 5);
        cats[1] = new Cat("Даниял", 5);
        cats[2] = new Cat("Кирилл", 5);

        plt.createPlate(); //Создаем тарелку с полной едой для Мурата, Кирилла и Данияла

        // Случай когда покушали все
        System.out.println(" ");
        System.out.println(" - Коты кушают");
        System.out.println(" ");
        for (int i = 0; i < cats.length; i++) {
            cats[i].catAte(plt);
            plt.addFood();
        }

        // Случай когда все голодны
        System.out.println(" ");
        System.out.println(" - Нет еды для котов");
        System.out.println(" ");
        for (int i = 0; i < cats.length; i++) {
            plt.decreaseAmount(5);
            plt.decreaseAmount(5);
            cats[i].catAte(plt);
        }

        // Вывод информации о сытости котов
        System.out.println("Информация о сытости котов");
        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].getName() + " - " +
                    (cats[i].isSatiety() ? "сыт" : "голоден")); //Тернарный оператор для вывода сытости кота [условие ? значение_если_истина : значение_если_ложь]
        }
    }
}