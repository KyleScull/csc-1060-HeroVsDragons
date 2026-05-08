public class Armor extends Item {
    private int hpBonus;

    public Armor(String name, int hpBonus) {
        super(name);
        this.hpBonus = hpBonus;
    }

    public int getHpBonus() {
        return hpBonus;
    }
}
