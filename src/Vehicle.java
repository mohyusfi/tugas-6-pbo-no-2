public class Vehicle extends GameObject implements Destructible {
    private int speed;
    private int fuel;

    public Vehicle(String name, int health, int x, int y, int speed, int fuel) {
        super(name, health, x, y);
        this.speed = speed;
        this.fuel = fuel;
    }

    @Override
    public void getInfo() {
        System.out.println("=== Vehicle ===");
        super.getInfo();
        System.out.println("Speed  : " + speed);
        System.out.println("Fuel   : " + fuel);
        System.out.println("Status : " + (isDestroyed() ? "Rusak" : "Siap jalan"));
    }

    public void drive() {
        if (isDestroyed()) {
            System.out.println(name + " tidak bisa berjalan karena rusak.");
            return;
        }

        if (fuel <= 0) {
            System.out.println(name + " tidak bisa berjalan karena bahan bakar habis.");
            return;
        }

        fuel -= 10;
        if (fuel < 0) {
            fuel = 0;
        }

        System.out.println(name + " melaju dengan kecepatan " + speed + " km/jam. Fuel tersisa: " + fuel);
    }

    @Override
    public void takeDamage(int damage) {
        if (isDestroyed()) {
            System.out.println(name + " sudah rusak total.");
            return;
        }

        health -= damage;
        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " terkena " + damage + " damage. Durability tersisa: " + health);
    }

    @Override
    public boolean isDestroyed() {
        return health <= 0;
    }
}
