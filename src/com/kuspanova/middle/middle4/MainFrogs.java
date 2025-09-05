package com.kuspanova.middle.middle4;

public class MainFrogs {
    public static void main(String[] args) {
        /**
         * Игра “Лягушки”.
         * Играют 2 человека. Каждому игроку создаётся по лягушке (объект класса Frog).
         * Игроки по-очереди бросают кость (в данном случае рандомное число от 1 до 6)
         * и сколько выпало, столько лягушка прыжков и сделает. Кто первый сделает 30 прыжков — тот и победил.
         * Подсказка: в классе Frog добавьте поле jumpСount — количество прыжков,
         * и при каждом прыжке увеличивайте это количество.
         */
        Frog firstFrog = new Frog();
        Frog secondFrog = new Frog();
        int step = (int) (Math.random() * 2) + 1;
        while (true) {
            if (step == 1) {
                System.out.println("--Ходит первый игрок--");
                firstFrog.addJumpCount((int) (Math.random() * 6) + 1);
                if (firstFrog.checkJump()) {
                    System.out.println("Выиграл первый игрок");
                    break;
                }
                System.out.println("Продолжаем играть...");
                step = 2;
            } else {
                System.out.println("--Ходит второй игрок--");
                secondFrog.addJumpCount((int) (Math.random() * 6) + 1);
                if (secondFrog.checkJump()) {
                    System.out.println("Выиграл второй игрок");
                    break;
                }
                System.out.println("Продолжаем играть...");
                step = 1;
            }
        }
        System.out.println("Результаты игры: первый игрок - " + firstFrog.getJumpCount()
                + ", второй игрок - " + secondFrog.getJumpCount());
    }
}

