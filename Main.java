package ru.netology;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> listBusiness = new ArrayList<>();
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
                    System.out.println("Добавлено!");
                    getlistBusiness(listBusiness);
                    break;
                case "2":
                    getlistBusiness(listBusiness);
                    break;
                case "3":
                    System.out.print("Введите номер в списке для удаления: ");
                    int numberList = Integer.parseInt(scanner.nextLine());
                    if (numberList < 0 || numberList - 1 > listBusiness.size()) {
                        System.out.println("Ошибка! Такого номера нет или вы ввели не цифры!");
                        break;
                    }
                    listBusiness.remove(numberList - 1);
                    System.out.println("Номер удален!");
                    getlistBusiness(listBusiness);
                    break;
                case "4":
                    System.out.print("Введите точный текст задачи для удаления: ");
                    String textList = scanner.nextLine();
                    if (listBusiness.contains(textList)) {
                        listBusiness.remove(textList);
                        System.out.println("Задача удалена!");
                        getlistBusiness(listBusiness);
                        break;
                    }
                    System.out.println("Напишите текст который совпадает с исходным текстом");
                    break;
                case "5":
                    System.out.print("Введите ключевое слово из задачи (задач) для удаления: ");
                    String wordList = scanner.nextLine();
                    int tempI = 0;
                    int tempSize = listBusiness.size();
                    while (tempI < listBusiness.size()) {
                        if (listBusiness.get(tempI).toLowerCase().contains(wordList.toLowerCase())) {
                            listBusiness.remove(tempI);
                        } else {
                            tempI++;
                        }
                    }
                    if (tempSize != listBusiness.size()) {
                        System.out.println("Дела с ключевым словом удалены!");
                        getlistBusiness(listBusiness);
                    } else {
                        System.out.println("Такого слова нет");
                    }
                    break;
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
                "4. Удалить дело по названию\n" +
                "5. Удалить по ключевому слову\n");
        System.out.print("Ваш выбор: ");
    }

    public static void getlistBusiness(List<String> list) {
        System.out.println("Ваш список дел: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + " " + list.get(i));
        }
    }
}







