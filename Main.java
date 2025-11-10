import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Лабораторная работа №5 — Шаблоны ООП и коллекции ===");
            System.out.println("1) Задание 1: Дроби (Fraction)");
            System.out.println("2) Задание 2: Количество мяуканий (Cat/Meowable)");
            System.out.println("3) Задание 3.5: Удалить из списка все элементы с указанным значением");
            System.out.println("4) Задание 4: Олимпиада — участники с максимальной суммой баллов");
            System.out.println("0) Выход");
            System.out.print("Выберите пункт меню: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Некорректный ввод.");
                continue;
            }

            switch (choice) {
                case 1 -> runFractions();
                case 2 -> runCats();
                case 3 -> runListRemoval();
                case 4 -> runOlympiad();
                case 0 -> {
                    System.out.println("Выход из программы...");
                    return;
                }
                default -> System.out.println("Нет такого пункта меню.");
            }
        }
    }

    // ---------- Задание 1 ----------
    private static void runFractions() {
        System.out.println("\n--- Задание 1: Дроби ---");

        try {
            System.out.print("Введите числитель: ");
            int num = Integer.parseInt(scanner.nextLine());
            System.out.print("Введите знаменатель (не 0): ");
            int den = Integer.parseInt(scanner.nextLine());

            Fraction f = new Fraction(num, den);
            System.out.println("Дробь: " + f + " = " + f.toDouble());

            System.out.print("Новый числитель (для демонстрации setNumerator): ");
            int newNum = Integer.parseInt(scanner.nextLine());
            f.setNumerator(newNum);
            System.out.println("После изменения: " + f + " = " + f.toDouble());

            Fraction f2 = new Fraction(newNum, den);
            System.out.println("Сравнение equals с другой дробью " + f2 + ": " + f.equals(f2));
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // ---------- Задание 2 ----------
    private static void runCats() {
        System.out.println("\n--- Задание 2: Количество мяуканий ---");

        System.out.print("Введите имя кота: ");
        String name = scanner.nextLine();
        Cat cat = new Cat(name);

        System.out.print("Введите количество мяуканий: ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Ошибка ввода, будет 5 по умолчанию.");
            n = 5;
        }

        Funs.meowsCare(cat, n);
        System.out.println(cat + " мяукал " + cat.getMeowCount() + " раз.");
    }

    // ---------- Задание 3 ----------
    private static void runListRemoval() {
        System.out.println("\n--- Задание 3: Удалить элементы списка ---");

        List<String> list = new ArrayList<>();
        System.out.println("Введите элементы списка через Enter (пустая строка — конец):");
        while (true) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) break;
            list.add(line);
        }

        System.out.println("Ваш список: " + list);
        System.out.print("Введите значение для удаления: ");
        String val = scanner.nextLine();

        ListRemover.removeAllOccurrences(list, val);
    }

    // ---------- Задание 4 ----------
    private static void runOlympiad() {
        System.out.println("\n--- Задание 4: Олимпиада ---");
        System.out.print("Введите имя файла (например, input.txt): ");
        String filename = scanner.nextLine().trim();

        List<Participant> list = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            int n = Integer.parseInt(fileScanner.nextLine().trim());

            for (int i = 0; i < n; i++) {
                String surname = fileScanner.next();
                String name = fileScanner.next();
                int s1 = fileScanner.nextInt();
                int s2 = fileScanner.nextInt();
                int s3 = fileScanner.nextInt();
                list.add(new Participant(surname, name, s1, s2, s3));
            }

            OlympiadAnalyzer.printBestParticipants(list);
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: не найден файл " + filename);
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}
