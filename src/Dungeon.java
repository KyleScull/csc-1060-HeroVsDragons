import java.util.Random;
import java.util.Scanner;
class Dungeon {
    private int size = 5;
    private Random random = new Random();

    public Dragon[] spawnDragons() {
        Dragon[] dragons = new Dragon[3];

        for (int i = 0; i < dragons.length; i++) {
            int x = random.nextInt(size);
            int y = random.nextInt(size);
            dragons[i] = new Dragon(100, 20, x, y);
        }

        return dragons;
    }

    public void moveHero(Hero hero, Scanner scanner) {
        System.out.println("Move: W(up), S(down), A(left), D(right)");
        String move = scanner.next();

        switch (move.toUpperCase()) {
            case "W":
                hero.move(0, 1);
                break;
            case "S":
                hero.move(0, -1);
                break;
            case "A":
                hero.move(-1, 0);
                break;
            case "D":
                hero.move(1, 0);
                break;
            default:
                System.out.println("Invalid move!");
        }

        System.out.println("Hero position: (" + hero.getX() + ", " + hero.getY() + ")");
    }

    public boolean isSamePosition(Hero hero, Dragon dragon) {
        return hero.getX() == dragon.getX() &&
                hero.getY() == dragon.getY();
    }
}