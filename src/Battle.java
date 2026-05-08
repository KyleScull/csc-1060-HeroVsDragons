import java.util.Random;

class BattleEngine {
    private Random random = new Random();

    public void heroAttack(Hero hero, Dragon dragon, int index) {
        int damage = random.nextInt(hero.getHeroDamage()) + 1;
        dragon.setDragonHP(dragon.getDragonHP() - damage);

        System.out.println("You hit Dragon " + (index + 1) + " for " + damage);
        if (dragon.getDragonHP() <= 0) {
            System.out.println("Dragon defeated!");

            dragon.dropLoot(hero);
        }
    }

    public void dragonAttack(Hero hero, Dragon dragon, int index) {
        if (dragon.getDragonHP() > 0) {
            int dmg = random.nextInt(dragon.getDragonDamage()) + 1;
            hero.setHeroHP(hero.getHeroHP() - dmg);

            System.out.println("Dragon " + (index + 1) + " hits you for " + dmg);
        }
    }
}