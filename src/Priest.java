public class Priest extends Character {

    private int mana;
    private final int MAX_MANA = 10;

    public Priest(String name) {
        super(name, 110, 15, 15, 12);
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
        return "Priest";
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
                    + " uses Divine Heal!");

            target.heal(40);

            mana -= 3;

            startCooldown();

            System.out.println(target.getName()
                    + "'s health was restored!");
        }
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nMana: " + mana + "/" + MAX_MANA;
    }
}