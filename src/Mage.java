public class Mage extends Character {

    private int mana;
    private final int MAX_MANA = 10;

    public Mage(String name) {
        super(name, 80, 35, 5, 15);
        mana = MAX_MANA;
    }

    public int getMana() {
        return mana;
    }

    public void restoreMana(int amount) {
        mana = Math.min(MAX_MANA, mana + amount);
    }

    @Override
    public String getCharacterClass() {
        return "Mage";
    }

    @Override
    public void specialAbility(Character target) {

        if (!canUseSpecialAbility()) {
            System.out.println("Special ability unavailable!");
        }
        else if (mana < 3) {
            System.out.println("Not enough mana!");
        }
        else {
            System.out.println(getName()
                    + " casts Fireball!");

            target.takeDamage(getAttack() * 3);

            mana -= 3;

            startCooldown();
        }
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nMana: " + mana + "/" + MAX_MANA;
    }
}