public class Main {
    public static void main(String[] args) {

//        Задача 1
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("\n");

//        Задача 2
        for (int i = 10; i > 0; i--) {
            System.out.println(i);
        }
        System.out.println("\n");

//        Задача 3
        for (int i = 0; i < 17; i += 2) {
            System.out.println(i);
        }
        System.out.println("\n");

//        Задача 4
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        System.out.println("\n");

//        Задача 5
        for (int i = 1904; i <= 2096; i++) {
            if ((i % 4 == 0 && i % 100 != 0) || i % 400 == 0) {
                System.out.println(i + " год является високосным");
            }
        }
        System.out.println("\n");

//        Задача 6
        for (int i = 7; i < 100; i += 7) {
            System.out.println(i);
        }
        System.out.println("\n");

//        Задача 7
        for (int i = 1; i <= 512; i *= 2) {
            System.out.println(i);
        }
        System.out.println("\n");

//        Задача 8
        int salary = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total += salary;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }
        System.out.println("\n");

//        Задача 9
        int salary1 = 29000;
        int total1 = 0;
        for (int i = 1; i <= 12; i++) {
            total1 += total1 / 100;
            total1 += salary1;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total1 + " рублей");
        }
        System.out.println("\n");

//        Задача 10
        int product;
        for (int i = 1; i <= 10; i++) {
            product = i * 2;
            System.out.println("2 * " + i + " = " + product);
        }
    }
}