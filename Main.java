import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthSystem auth = new AuthSystem();

        System.out.println("=== Selamat Datang di Spirit of Nusantara ===");

        boolean masuk = false;
        while (!masuk) {
            System.out.print("\nPilih (1) Register atau (2) Login: ");
            String pilihan = scanner.nextLine();

            System.out.print("Masukkan username: ");
            String username = scanner.nextLine();
            System.out.print("Masukkan password: ");
            String password = scanner.nextLine();

            if (pilihan.equals("1")) {
                masuk = auth.register(username, password);
            } else if (pilihan.equals("2")) {
                masuk = auth.login(username, password);
            } else {
                System.out.println(" Pilihan tidak valid.");
            }
        }

        // Game dimulai setelah login
        Player player = new Player(auth.getLoggedInUser(), 2, 2);
        Map map = new Map();

        boolean bermain = true;
        while (bermain) {
            map.printMap(player.getX(), player.getY());
            System.out.println("Lokal Support: " + map.getLokalSupport() + " | Korporat Support: " + map.getKorporatSupport());
            System.out.print("\nArah gerak (W/A/S/D), atau 'Q' untuk keluar: ");
            String perintah = scanner.nextLine();

            if (perintah.equalsIgnoreCase("Q")) {
                bermain = false;
                System.out.println("Terima kasih telah bermain, " + player.getName() + "!");
            } else {
                player.move(perintah, map.getMapSize());
                map.tileAction(player.getX(), player.getY());
            }
        }

        scanner.close();
    }
}
