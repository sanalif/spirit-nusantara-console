import java.util.ArrayList;

public class AuthSystem {
    private ArrayList<String> usernames = new ArrayList<>();
    private ArrayList<String> passwords = new ArrayList<>();
    private String loggedInUser = null;

    public boolean register(String username, String password) {
        if (usernames.contains(username)) {
            System.out.println(" Username sudah terdaftar.");
            return false;
        }
        usernames.add(username);
        passwords.add(password);
        System.out.println(" Registrasi berhasil. Silakan login.");
        return false; 
    }

    public boolean login(String username, String password) {
        for (int i = 0; i < usernames.size(); i++) {
            if (usernames.get(i).equals(username) && passwords.get(i).equals(password)) {
                loggedInUser = username;
                System.out.println(" Login berhasil. Selamat datang, " + username + "!");
                return true;
            }
        }
        System.out.println(" Username atau password salah.");
        return false;
    }

    public String getLoggedInUser() {
        return loggedInUser;
    }
}
