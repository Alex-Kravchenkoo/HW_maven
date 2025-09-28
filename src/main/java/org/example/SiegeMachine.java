package org.example;

public class SiegeMachine {
    String name;
    short damage;
    String color;
    short durability;
}

class Trebuchet extends SiegeMachine {
    short ammoCount;

    void throwProjectle() {
        if (ammoCount > 0) {
            System.out.println(name + " метает снаряд, нанося " + damage + " урона. Осталось " +
                    --ammoCount + " снарядов.");
        } else {
            System.out.println(name + " снарядов больше нет. Бегите, глупцы!");
        }
    }
}

class Ballista extends SiegeMachine {
    short ammoCount;

    void shootBolt() {
        if (ammoCount > 0) {
            System.out.println(name + " Стреляет стрелой, нанося " + damage + " урона. Осталось " +
                    --ammoCount + " стрел.");
        } else {
            System.out.println(name + " стрел больше нет. Бегите, глупцы!");
        }
    }
}

class Ram extends SiegeMachine {
    void ramAttack() {
        System.out.println(name + " таранит ворота, нанося " + damage + " урона.");
    }
}


