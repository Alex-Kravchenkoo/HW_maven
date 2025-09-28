package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Trebuchet treb1 = new Trebuchet();
        treb1.name = "Требушет Дора";
        treb1.damage = 100;
        treb1.color = "Коричневый";
        treb1.durability = 500;
        treb1.ammoCount = 2;

        System.out.println("Создана осадная машина: ");
        System.out.println("Имя " + treb1.name);
        System.out.println("Урон " + treb1.damage);
        System.out.println("Цвет " + treb1.color);
        System.out.println("Прочность " + treb1.durability);
        System.out.println("Количество снарядов " + treb1.ammoCount);

        treb1.throwProjectle();
        treb1.throwProjectle();
        treb1.throwProjectle();

        Ballista bal1 = new Ballista();
        bal1.name = "Баллиста Ганс";
        bal1.damage = 30;
        bal1.color = "Коричневый";
        bal1.durability = 250;
        bal1.ammoCount = 2;

        System.out.println("Создана осадная машина: ");
        System.out.println("Имя " + bal1.name);
        System.out.println("Урон " + bal1.damage);
        System.out.println("Цвет " + bal1.color);
        System.out.println("Прочность " + bal1.durability);
        System.out.println("Количество снарядов " + bal1.ammoCount);

        bal1.shootBolt();
        bal1.shootBolt();
        bal1.shootBolt();

        Scanner scanner = new Scanner(System.in);
        Trebuchet treb2 = new Trebuchet();
        System.out.println("Введите имя требушета:");
        treb2.name = scanner.nextLine();
        System.out.println("Введите урон: ");
        treb2.damage = scanner.nextShort();
        scanner.nextLine();
        System.out.println("Введите цвет: ");
        treb2.color = scanner.nextLine();
        System.out.println("Введите прочность: ");
        treb2.durability = scanner.nextShort();
        System.out.println("Введите количество снарядов: ");
        treb2.ammoCount = scanner.nextShort();

        System.out.println("Создана осадная машина: ");
        System.out.println("Имя " + treb2.name);
        System.out.println("Урон " + treb2.damage);
        System.out.println("Цвет " + treb2.color);
        System.out.println("Прочность " + treb2.durability);
        System.out.println("Количество снарядов " + treb2.ammoCount);
    }
}