class Dragon {
    private int hp;
    private int damage;
    private int x;
    private int y;

    public Dragon(int hp, int damage, int x, int y) {
        this.hp = hp;
        this.damage = damage;
        this.x = x;
        this.y = y;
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