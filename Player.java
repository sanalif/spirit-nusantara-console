public class Player {
    private String name;
    private int x;
    private int y;

    public Player(String name, int startX, int startY) {
        this.name = name;
        this.x = startX;
        this.y = startY;
    }

    public void move(String direction, int mapSize) {
        switch (direction.toUpperCase()) {
            case "W":
                if (y > 0) y--;
                break;
            case "S":
                if (y < mapSize - 1) y++;
                break;
            case "A":
                if (x > 0) x--;
                break;
            case "D":
                if (x < mapSize - 1) x++;
                break;
            default:
                System.out.println(" Perintah tidak dikenali.");
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getName() {
        return name;
    }
}
