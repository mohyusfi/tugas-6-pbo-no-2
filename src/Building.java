public class Building extends GameObject implements Destructible {
    private int defense;
    private int floors;

    public Building(String name, int health, int x, int y, int defense, int floors) {
        super(name, health, x, y);
        this.defense = defense;
        this.floors = floors;
    }

    @Override
    public void getInfo() {
        System.out.println("=== Building ===");
        super.getInfo();
        System.out.println("Defense: " + defense);
        System.out.println("Floors : " + floors);
        System.out.println("Status : " + (isDestroyed() ? "Runtuh" : "Terlindungi"));
    }

    public void protect() {
        if (isDestroyed()) {
            System.out.println(name + " sudah runtuh dan tidak bisa meningkatkan pertahanan.");
            return;
        }

        defense += 5;
        System.out.println(name + " meningkatkan pertahanan. Defense sekarang: " + defense);
    }

    @Override
    public void takeDamage(int damage) {
        if (isDestroyed()) {
            System.out.println(name + " sudah runtuh.");
            return;
        }

        int actualDamage = Math.max(0, damage - defense);
        health -= actualDamage;
        if (health < 0) {
            health = 0;
        }

        System.out.println(
            name + " menerima serangan " + damage + ". Damage setelah defense: " + actualDamage + ". Sisa health: " + health
        );
    }

    @Override
    public boolean isDestroyed() {
        return health <= 0;
    }
}
