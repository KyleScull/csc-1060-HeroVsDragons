import java.util.ArrayList;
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
        this.inventory = new ArrayList<>();
    }
    private ArrayList<Item> inventory;
    private Weapon equippedWeapon;
    private Armor equippedArmor;
    private int gold;

    public int getHeroHP() {
        int bonus = (equippedArmor != null) ? equippedArmor.getHpBonus() : 0;
        return heroHP + bonus;
    }

    public void setHeroHP(int hp) {
        this.heroHP = hp;
    }

    public int getHeroDamage() {
        int bonus = (equippedWeapon != null) ? equippedWeapon.getDamageBonus() : 0;
        return heroDamage + bonus;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }
    public void equipWeapon(Weapon weapon) {
        equippedWeapon = weapon;
    }

    public void equipArmor(Armor armor) {
        equippedArmor = armor;
    }
    public void addItem(Item item) {
        inventory.add(item);
        System.out.println(item.getName() + " added to inventory.");
    }

    public void addGold(int amount) {
        gold += amount;
        System.out.println("Picked up " + amount + " gold. Total: " + gold);
    }

    public int getGold() {
        return gold;
    }
    public void move(int dx, int dy) {
        x += dx;
        y += dy;

        System.out.println("Hero moved to (" + x + ", " + y + ")");
    }

}