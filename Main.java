package ru.netology;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws NumberFormatException {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> listBusiness = new ArrayList<>();
        boolean isContinue = true;
        while (isContinue) {
            shouOption();
            String option = scanner.nextLine();
            switch (option) {
                case "0":
                    isContinue = false;
                    break;
                case "1":
                    System.out.print("Введите название задачи: ");
                    listBusiness.add(scanner.nextLine());
                    System.out.println("Добавлено! " +
                            "Ваш список дел:\n" +
                            listBusiness);
                    break;
                case "2":
                    System.out.println("Ваш список дел: ");
                    for (int i = 0; i < listBusiness.size(); i++) {
                        System.out.println((i + 1) + " " + listBusiness.get(i));
                    }
                    break;
                case "3":
                    System.out.print("Введите номер в списке для удаления: ");
                    try {
                        int namberList = Integer.parseInt(scanner.nextLine());
                        listBusiness.remove(namberList - 1);
                    } catch (IndexOutOfBoundsException | NumberFormatException e) {
                        System.out.println("Ошибка! Такого номера нет или вы ввели не цифры!");
                        break;
                        // throw new NumberFormatException("Введите номер дела цифрой");
                    }
                    System.out.println("Удалено! ");
                    break;

                case "4":
                    System.out.print("Введите точный текст задачи для удаления: ");
                    String textList = scanner.nextLine();
                    if (listBusiness.stream().anyMatch(textList::equals)) {
                        listBusiness.remove(textList);
                        System.out.println("Удалено! " +
                                "Ваш обновлённый список дел:\n" + listBusiness);
                        break;
                    } else {
                        System.out.println("Напишите текст который совпадает с исходным текстом");
                        break;
                    }
                default:
                    System.out.println("Такой команды нет!");
            }
        }
    }

    public static void shouOption() {
        System.out.println("Выберите операцию:\n" +
                "\n" +
                "0. Выход из программы\n" +
                "1. Добавить дело\n" +
                "2. Показать дела\n" +
                "3. Удалить дело по номеру\n" +
                "4. Удалить дело по названию\n");
        System.out.print("Ваш выбор: ");
    }
}













