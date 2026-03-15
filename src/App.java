import java.util.Scanner;

public class App {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Character character = new Character("Knight", 100, 0, 0, 10, "Sword");
        Vehicle vehicle = new Vehicle("Tank", 120, 5, 2, 60, 100);
        Building building = new Building("Castle", 200, 10, 10, 15, 4);
        Monster monster = new Monster("Dragon", 20, 10);

        int choice;
        do {
            showMenu();
            choice = readInt("Pilih menu: ");
            System.out.println();

            switch (choice) {
                case 1:
                    character.getInfo();
                    System.out.println();
                    vehicle.getInfo();
                    System.out.println();
                    building.getInfo();
                    System.out.println();
                    monster.getInfo();
                    break;
                case 2:
                    moveObject(character);
                    break;
                case 3:
                    moveObject(vehicle);
                    break;
                case 4:
                    character.attack();
                    break;
                case 5:
                    vehicle.drive();
                    break;
                case 6:
                    building.protect();
                    break;
                case 7:
                    monster.attack(character);
                    break;
                case 8:
                    monster.attack(vehicle);
                    break;
                case 9:
                    monster.attack(building);
                    break;
                case 10:
                    monster.roar();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
                    break;
            }

            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("===== GAME OBJECT MENU =====");
        System.out.println("1. Lihat info semua object");
        System.out.println("2. Pindahkan character");
        System.out.println("3. Pindahkan vehicle");
        System.out.println("4. Character attack");
        System.out.println("5. Vehicle drive");
        System.out.println("6. Building protect");
        System.out.println("7. Monster attack character");
        System.out.println("8. Monster attack vehicle");
        System.out.println("9. Monster attack building");
        System.out.println("10. Monster roar");
        System.out.println("0. Keluar");
    }

    private static void moveObject(GameObject object) {
        int x = readInt("Masukkan posisi x baru: ");
        int y = readInt("Masukkan posisi y baru: ");
        object.move(x, y);
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }

            System.out.println("Input harus berupa angka.");
            scanner.next();
        }
    }
}
