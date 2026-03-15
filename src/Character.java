public class Character extends GameObject implements Destructible {
    private int level;
    private String weapon;

    public Character(String name, int health, int x, int y, int level, String weapon) {
        super(name, health, x, y);
        this.level = level;
        this.weapon = weapon;
    }

    @Override
    public void getInfo() {
        System.out.println("=== Character ===");
        super.getInfo();
        System.out.println("Level  : " + level);
        System.out.println("Weapon : " + weapon);
        System.out.println("Status : " + (isDestroyed() ? "Hancur/Kalah" : "Aktif"));
    }

    public void attack() {
        if (isDestroyed()) {
            System.out.println(name + " tidak bisa menyerang karena sudah kalah.");
            return;
        }
        System.out.println(name + " menyerang menggunakan " + weapon + ".");
    }

    @Override
    public void takeDamage(int damage) {
        if (isDestroyed()) {
            System.out.println(name + " sudah kalah.");
            return;
        }

        health -= damage;
        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " menerima " + damage + " damage. Sisa health: " + health);
    }

    @Override
    public boolean isDestroyed() {
        return health <= 0;
    }
}
