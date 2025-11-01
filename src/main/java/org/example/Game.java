package org.example;

import org.example.factory.HeroFactory;
import org.example.model.*;
import org.example.observer.*;
import org.example.strategy.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    private int size = 15;
    private Hero[][] field;
    private List<Hero> heroes;
    private List<GameObserver> observers;
    private Scanner sc;
    private Hero currentHero;

    public Game() {
        field = new Hero[size][size];
        heroes = new ArrayList<>();
        observers = new ArrayList<>();
        sc = new Scanner(System.in);
        observers.add(new GameLogger("Логгер"));
        observers.add(new GameAnnouncer("Сообщения"));
    }

    public void start() {
        System.out.println("Игра героев");
        System.out.println("1 - Добавить героя");
        System.out.println("2 - Выбрать героя");
        System.out.println("3 - Двигаться");
        System.out.println("4 - Атаковать");
        System.out.println("5 - Показать поле");
        System.out.println("6 - Показать героев");
        System.out.println("7 - Сменить стратегию");
        System.out.println("8 - Лечиться");
        System.out.println("9 - Выход");

        while (true) {
            System.out.println();
            displayField();
            System.out.println();
            
            if (currentHero != null && currentHero.isAlive()) {
                System.out.println("Герой: " + currentHero.getName() + " (" + currentHero.getX() + ", " + currentHero.getY() + ")");
            }
            System.out.print("Команда: ");
            String command = sc.nextLine();

            if (command.equals("1")) {
                addHero();
            } else if (command.equals("2")) {
                selectHero();
            } else if (command.equals("3")) {
                moveHero();
            } else if (command.equals("4")) {
                attack();
            } else if (command.equals("5")) {
                displayField();
            } else if (command.equals("6")) {
                showHeroes();
            } else if (command.equals("7")) {
                changeStrategy();
            } else if (command.equals("8")) {
                healHero();
            } else if (command.equals("9")) {
                break;
            } else {
                System.out.println("?");
            }
        }
    }

    private void addHero() {
        System.out.println("Тип героя:");
        System.out.println("1 - Воин");
        System.out.println("2 - Маг");
        System.out.println("3 - Лучник");

        int choice = sc.nextInt();
        sc.nextLine();

        HeroType type = null;
        if (choice == 1) {
            type = HeroType.warrior;
        } else if (choice == 2) {
            type = HeroType.mag;
        } else if (choice == 3) {
            type = HeroType.archer;
        } else {
            return;
        }

        System.out.print("Имя: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            name = "Герой" + (heroes.size() + 1);
        }

        int x = 0;
        int y = 0;
        boolean found = false;

        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                if (getHeroAt(i, j) == null) {
                    x = i;
                    y = j;
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("Нет места");
            return;
        }

        Hero hero = HeroFactory.createHero(type, name);
        hero.setPosition(x, y);
        for (GameObserver observer : observers) {
            hero.addObserver(observer);
        }
        addHero(hero, x, y);
        System.out.println("Герой добавлен на (" + x + ", " + y + ")");
    }

    private void selectHero() {
        List<Hero> aliveHeroes = new ArrayList<>();
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                aliveHeroes.add(hero);
            }
        }

        if (aliveHeroes.isEmpty()) {
            System.out.println("Нет героев");
            return;
        }

        for (int i = 0; i < aliveHeroes.size(); i++) {
            Hero h = aliveHeroes.get(i);
            System.out.println((i + 1) + " - " + h.getName() + " " + h.getHealth() + "/" + h.getMaxHealth());
        }

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice >= 1 && choice <= aliveHeroes.size()) {
            currentHero = aliveHeroes.get(choice - 1);
        }
    }

    private void moveHero() {
        if (!checkHero()) {
            return;
        }

        System.out.println("Направление: 1-Вверх 2-Вниз 3-Влево 4-Вправо");
        int choice = sc.nextInt();
        sc.nextLine();

        int x = currentHero.getX();
        int y = currentHero.getY();
        int newX = x;
        int newY = y;

        if (choice == 1) {
            newY = y - 1;
        } else if (choice == 2) {
            newY = y + 1;
        } else if (choice == 3) {
            newX = x - 1;
        } else if (choice == 4) {
            newX = x + 1;
        } else {
            return;
        }

        if (!moveHero(currentHero, newX, newY)) {
            System.out.println("Нельзя туда пойти");
        }
    }

    private void attack() {
        if (!checkHero()) {
            return;
        }

        List<Hero> targets = getNearbyHeroes(currentHero, 10.0);
        if (targets.isEmpty()) {
            System.out.println("Нет целей");
            return;
        }

        for (int i = 0; i < targets.size(); i++) {
            System.out.println((i + 1) + " - " + targets.get(i).getName() + " " + targets.get(i).getHealth());
        }

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice >= 1 && choice <= targets.size()) {
            Hero target = targets.get(choice - 1);
            if (currentHero.canAttack(target)) {
                currentHero.attack(target);
                if (!target.isAlive()) {
                    removeHero(target);
                }
            }
        }
    }

    private void displayField() {
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                Hero hero = field[x][y];
                if (hero != null && hero.isAlive()) {
                    System.out.print(hero.getHeroType().getName().charAt(0) + " ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    private void showHeroes() {
        if (heroes.isEmpty()) {
            System.out.println("Нет героев");
            return;
        }

        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                System.out.println(hero.getName() + " " + hero.getHealth() + "/" + hero.getMaxHealth() +
                                 " (" + hero.getX() + ", " + hero.getY() + ")");
            }
        }
    }

    private void changeStrategy() {
        if (!checkHero()) {
            return;
        }

        System.out.println("1-Ближний 2-Дальний 3-Магия");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            currentHero.changeStrategy(new MeleeStrategy());
        } else if (choice == 2) {
            currentHero.changeStrategy(new RangedStrategy());
        } else if (choice == 3) {
            currentHero.changeStrategy(new MagicStrategy());
        }
    }

    private void healHero() {
        if (currentHero != null && currentHero.isAlive()) {
            currentHero.heal(20);
        }
    }

    private boolean checkHero() {
        if (currentHero == null || !currentHero.isAlive()) {
            System.out.println("Выберите героя");
            return false;
        }
        return true;
    }

    private void addHero(Hero hero, int x, int y) {
        if (x >= 0 && x < size && y >= 0 && y < size && field[x][y] == null) {
            hero.setPosition(x, y);
            field[x][y] = hero;
            heroes.add(hero);
        }
    }

    private boolean moveHero(Hero hero, int newX, int newY) {
        if (newX < 0 || newX >= size || newY < 0 || newY >= size) {
            return false;
        }
        if (field[newX][newY] != null && field[newX][newY] != hero) {
            return false;
        }
        field[hero.getX()][hero.getY()] = null;
        hero.setPosition(newX, newY);
        field[newX][newY] = hero;
        return true;
    }

    private Hero getHeroAt(int x, int y) {
        if (x >= 0 && x < size && y >= 0 && y < size) {
            return field[x][y];
        }
        return null;
    }

    private void removeHero(Hero hero) {
        int x = hero.getX();
        int y = hero.getY();
        if (x >= 0 && x < size && y >= 0 && y < size) {
            field[x][y] = null;
        }
        heroes.remove(hero);
    }

    private List<Hero> getNearbyHeroes(Hero hero, double maxDist) {
        List<Hero> nearby = new ArrayList<>();
        for (Hero other : heroes) {
            if (other != hero && other.isAlive() && hero.getDistance(other) <= maxDist) {
                nearby.add(other);
            }
        }
        return nearby;
    }
}
