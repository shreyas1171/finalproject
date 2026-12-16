public abstract class Character implements Attackable {

    private String name;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private int speed;
    private int cooldown;

    public Character(String name, int health, int attack,
                     int defense, int speed) {

        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.cooldown = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public int getCooldown() {
        return cooldown;
    }

    // Setters
    public void setHealth(int health) {
        this.health = Math.max(0,
                Math.min(health, maxHealth));
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    // Check if character is alive
    public boolean isAlive() {
        return health > 0;
    }

    // Check if special ability is available
    public boolean canUseSpecialAbility() {
        return cooldown == 0 && isAlive();
    }

    // Activate cooldown
    public void startCooldown() {
        cooldown = 2;
    }

    // Called after a turn without a successful special
    public void reduceCooldown() {
        if (cooldown > 0) {
            cooldown--;
        }
    }

    // Called at the beginning of each new round
    public void startRound() {
        // Subclasses can override this method.
    }

    // Receive damage
    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);

        setHealth(health - actualDamage);

        System.out.println(name + " received "
                + actualDamage + " damage.");
    }

    public int getBaseAttack() {
        return attack;
    }

    public void startCooldown(int turns) {
        cooldown = Math.max(0, turns);
    }

    @Override
    public void attack(Character target) {
        basicAttack(target);
    }

    // Basic attack
    public void basicAttack(Character target) {
        if (isAlive() && target.isAlive()) {
            System.out.println(name + " attacks "
                    + target.getName());

            target.takeDamage(getAttack());
        }
    }

    // Restore health
    public void heal(int amount) {
        setHealth(health + amount);
    }

    // Abstract methods
    public abstract void specialAbility(Character target);

    public abstract String getCharacterClass();

    @Override
    public String toString() {
        return "Name: " + name
                + "\nClass: " + getCharacterClass()
                + "\nHealth: " + health + "/" + maxHealth
                + "\nAttack: " + getAttack()
                + "\nDefense: " + defense
                + "\nSpeed: " + speed
                + "\nCooldown: " + cooldown;
    }
}