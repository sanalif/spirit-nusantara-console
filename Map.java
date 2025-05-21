public class Map {
    private final int MAP_SIZE = 5;
    private String[][] map = {
        {"Hutan", "Sawah", "Rumah", "Kebun", "Pabrik"},
        {"Sawah", "Rumah", "Kebun", "Pabrik", "Hutan"},
        {"Rumah", "Kebun", "Kamu", "Sawah", "Rumah"},
        {"Kebun", "Pabrik", "Sawah", "Rumah", "Kebun"},
        {"Pabrik", "Hutan", "Rumah", "Kebun", "Sawah"}
    };

    private boolean[][] visited = new boolean[MAP_SIZE][MAP_SIZE];

    private int lokalSupport = 50;
    private int korporatSupport = 50;

    public int getMapSize() {
        return MAP_SIZE;
    }

    public String getTile(int x, int y) {
        return map[y][x];
    }

    private char getTileChar(String tile) {
        switch (tile) {
            case "Hutan":
                return 'H';
            case "Sawah":
                return 'S';
            case "Rumah":
                return 'R';
            case "Kebun":
                return 'K';
            case "Pabrik":
                return 'P';
            default:
                return '?';
        }
    }

    public void printMap(int playerX, int playerY) {
        System.out.println("\nPeta CyberKampung:");
        for (int y = 0; y < MAP_SIZE; y++) {
            for (int x = 0; x < MAP_SIZE; x++) {
                if (x == playerX && y == playerY) {
                    System.out.print("[@]");
                } else {
                    char tileChar = getTileChar(map[y][x]);
                    System.out.print("[" + tileChar + "]");
                }
            }
            System.out.println();
        }

        System.out.println("\nLegenda:");
        System.out.println("[H] = Hutan");
        System.out.println("[S] = Sawah");
        System.out.println("[R] = Rumah");
        System.out.println("[K] = Kebun");
        System.out.println("[P] = Pabrik");
        System.out.println("[@] = Kamu (Player)");
    }

    public void tileAction(int x, int y) {
        String tile = map[y][x];
        System.out.println("\nKamu berada di " + tile);

        if (!visited[y][x]) {
            switch (tile) {
                case "Hutan":
                    System.out.println("Kamu menjelajah hutan dan menemukan buah-buahan segar.");
                    lokalSupport += 2;
                    korporatSupport -= 1;
                    break;
                case "Sawah":
                    System.out.println("Kamu membantu petani menanam padi.");
                    lokalSupport += 3;
                    break;
                case "Rumah":
                    System.out.println("Kamu beristirahat di rumah.");
                    break;
                case "Kebun":
                    System.out.println("Kamu memanen sayur organik di kebun.");
                    lokalSupport += 2;
                    break;
                case "Pabrik":
                    System.out.println("Kamu melihat robot korporasi sedang bekerja.");
                    korporatSupport += 3;
                    lokalSupport -= 2;
                    break;
            }
            visited[y][x] = true; 
        } else {
            System.out.println("Kamu sudah pernah ke sini sebelumnya.");
        }

        if (lokalSupport > 100) lokalSupport = 100;
        if (korporatSupport > 100) korporatSupport = 100;
        if (lokalSupport < 0) lokalSupport = 0;
        if (korporatSupport < 0) korporatSupport = 0;
    }

    public int getLokalSupport() {
        return lokalSupport;
    }

    public int getKorporatSupport() {
        return korporatSupport;
    }
}
