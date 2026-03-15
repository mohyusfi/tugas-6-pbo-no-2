public class Monster {
    private String name;
    private int damage;
    private int rageLevel;

    public Monster(String name, int damage, int rageLevel) {
        this.name = name;
        this.damage = damage;
        this.rageLevel = rageLevel;
    }

    public void attack(Destructible target) {
        int totalDamage = damage + rageLevel;
        System.out.println(name + " menyerang dengan total damage " + totalDamage + ".");
        target.takeDamage(totalDamage);
    }

    public void roar() {
        rageLevel += 5;
        System.out.println(name + " mengaum keras. Rage level sekarang: " + rageLevel);
    }

    public void getInfo() {
        System.out.println("=== Monster ===");
        System.out.println("Nama      : " + name);
        System.out.println("Damage    : " + damage);
        System.out.println("Rage Level: " + rageLevel);
    }
}
