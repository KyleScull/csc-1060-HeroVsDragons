public class Hero {

    private int heroHP;
    private int heroDamage;
    private int x;
    private int y;

    public Hero(int heroHP, int heroDamage) {
        this.heroHP = heroHP;
        this.heroDamage = heroDamage;
        this.x = 0;
        this.y = 0;
    }

    public int getHeroHP() {
        return heroHP;
    }

    public void setHeroHP(int heroHP) {
        this.heroHP = heroHP;
    }

    public int getHeroDamage() {
        return heroDamage;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // ✅ THIS is required for your Dungeon class
    public void move(int dx, int dy) {
        x += dx;
        y += dy;

        System.out.println("Hero moved to (" + x + ", " + y + ")");
    }

    public void move(String move) {
    }
}