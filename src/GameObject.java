public abstract class GameObject {
    protected String name;
    protected int health;
    protected int x;
    protected int y;

    public GameObject(String name, int health, int x, int y) {
        this.name = name;
        this.health = health;
        this.x = x;
        this.y = y;
    }

    public void getInfo() {
        System.out.println("Nama   : " + name);
        System.out.println("Health : " + health);
        System.out.println("Posisi : (" + x + ", " + y + ")");
    }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println(name + " berpindah ke posisi (" + x + ", " + y + ").");
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }
}
