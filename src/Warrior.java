public class Warrior extends Character {
    private int rage;
    private final int MAX_RAGE = 6;

    public Warrior(String name) {
        super(name, 120, 25, 15, 10);
        rage = 0;
    }

    public int getRage() { return rage; }

    public void gainRage(int amount) {
        rage = Math.min(MAX_RAGE, rage + amount);
    }

    @Override
    public int getAttack() { return getBaseAttack() + rage; }

    @Override
    public void basicAttack(Character target) {
        if (isAlive() && target.isAlive()) {
            super.basicAttack(target);
            gainRage(2);
        }
    }

    @Override
    public void specialAbility(Character target) {
        if (!canUseSpecialAbility()) {
            System.out.println("Special ability unavailable!");
        } else if (rage < 3) {
            System.out.println("Not enough rage!");
        } else {
            System.out.println(getName() + " uses Rage Strike!");
            target.takeDamage(getAttack() * 2);
            rage -= 3;
            startCooldown();
        }
    }

    @Override
    public String getCharacterClass() { return "Warrior"; }

    @Override
    public String toString() {
        return super.toString() + "\nRage: " + rage + "/" + MAX_RAGE;
    }
}
