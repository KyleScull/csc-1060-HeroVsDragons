import java.util.Random;

class Dragon {
    private int hp;
    private int damage;
    private int x;
    private int y;

    private Item[] lootTable ={
            new Weapon("Iron Sword", 5),
            new Armor("Iron Armor", 7),
            new Weapon("Magic Staff", 10),
            new Armor("Hero Shield", 12)
    };
    public Dragon(int hp, int damage, int x, int y) {
        this.hp = hp;
        this.damage = damage;
        this.x = x;
        this.y = y;
    }
    public void dropLoot(Hero hero) {
        Random rand = new Random();
        int goldDrop = rand.nextInt(41) + 10;
        System.out.println("Dragon dropped " + goldDrop + " gold");
        hero.addGold(goldDrop);

        if (rand.nextDouble() < 0.5) {
            Item item = lootTable[rand.nextInt(lootTable.length)];
            hero.getInventory().add(item);
        } else {
            System.out.println("No items dropped");
        }

    }

    public int getDragonHP() {
        return hp;
    }

    public void setDragonHP(int hp) {
        this.hp = hp;
    }

    public int getDragonDamage() {
        return damage;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}