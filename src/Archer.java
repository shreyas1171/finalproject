public class Archer extends Character {

    private int arrows;
    private final int MAX_ARROWS = 15;

    public Archer(String name) {
        super(name, 100, 25, 10, 25);
        arrows = 10;
    }

    public int getArrows() {
        return arrows;
    }

    public void restoreArrows(int amount) {
        arrows = Math.min(MAX_ARROWS, arrows + amount);
    }

    @Override
    public void startRound() {
        super.startRound();
        restoreArrows(2);
    }

    @Override
    public String getCharacterClass() {
        return "Archer";
    }

    @Override
    public void specialAbility(Character target) {

        if (!canUseSpecialAbility()) {
            System.out.println("Special ability unavailable!");
        }
        else if (arrows < 3) {
            System.out.println("Not enough arrows!");
        }
        else {
            System.out.println(getName()
                    + " uses Arrow Barrage!");

            for (int i = 0; i < 3; i++) {
                if (target.isAlive()) {
                    target.takeDamage(getAttack());
                }
            }

            arrows -= 3;

            startCooldown();
        }
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nArrows: " + arrows + "/" + MAX_ARROWS;
    }
}
