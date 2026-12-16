public class Rogue extends Character {

    private int energy;
    private final int MAX_ENERGY = 100;

    public Rogue(String name) {
        super(name, 90, 30, 8, 35);
        energy = MAX_ENERGY;
    }

    public int getEnergy() {
        return energy;
    }

    @Override
    public String getCharacterClass() {
        return "Rogue";
    }

    @Override
    public void specialAbility(Character target) {

        if (!canUseSpecialAbility()) {
            System.out.println("Special ability unavailable!");
        }
        else if (energy < 25) {
            System.out.println("Not enough energy!");
        }
        else {
            System.out.println(getName()
                    + " uses Shadow Strike!");

            int damage = getAttack() * 2
                    + target.getDefense();

            target.takeDamage(damage);

            energy -= 25;

            startCooldown();
        }
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nEnergy: " + energy + "/" + MAX_ENERGY;
    }
}