import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SimpleSchoolApp {

    public static class User {
        private int id;
        private String username;
        private String password;
        private String role;
        public User(int id, String username, String password, String role) {
            this.id = id;
            this.username = username;
            this.password = password;
            this.role = role;
        }
        public int getId() { return id; }
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getRole() { return role; }
    }


    private static final Map<String, User> USERS_DB = new HashMap<>();


    private static final Map<String, List<String>> TIMETABLE_DB = new HashMap<>();

    private static int nextUserId = 302;
    static {

        USERS_DB.put("admin", new User(101, "admin", "admin123", "Admin"));
        USERS_DB.put("prof", new User(201, "prof_ahmed", "prof123", "Prof"));
        USERS_DB.put("etud", new User(301, "etud_fatima", "etud123", "Etudiant"));


        TIMETABLE_DB.put("Prof", new ArrayList<>(List.of(
                "Java Programming - Monday 09:00",
                "Databases (SQL) - Wednesday 14:00"
        )));
        TIMETABLE_DB.put("Etudiant", new ArrayList<>(List.of(
                "Math - Monday 10:30",
                "Physics - Tuesday 08:00"
        )));
    }


    public static User authenticate(String username, String password) {
        User user = USERS_DB.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }


    public static void adminMenu(Scanner scanner) {
        System.out.println("\n--- MENU  ADMIN ---");
        System.out.println("1. add Emploi l'Prof.");
        System.out.println("2. add Emploi l'Etudiant.");
        System.out.println("3. return to Login (Logout).");
        System.out.print("Enter the job number.: ");

        String choice = scanner.nextLine();

        if (choice.equals("1") || choice.equals("2")) {
            String role = choice.equals("1") ? "Prof" : "Etudiant";
            System.out.print("Enter the subject and time.(e.g., Anglais - Tuesday 10:00): ");
            String newEntry = scanner.nextLine();


            TIMETABLE_DB.get(role).add(newEntry);
            System.out.println("Success! A new schedule has been added to " + role + ".");

        } else if (choice.equals("3")) {
            System.out.println("Logout Admin...");
        } else {
            System.out.println("Wrong choice. Try again..");
        }
    }


    public static void displayContent(User user, Scanner scanner) {
        String role = user.getRole();

        System.out.println("\n-------------------------------------------");
        System.out.println("welcome " + role + " " + user.getUsername() + ".");

        if (role.equals("Admin")) {

            adminMenu(scanner);

        } else {

            System.out.println("Role: " + role + ".This is your updated schedule.:");

            List<String> timetable = TIMETABLE_DB.get(role);

            if (timetable != null && !timetable.isEmpty()) {
                for (String course : timetable) {
                    System.out.println("  -> " + course);
                }
            } else {
                System.out.println("  Ma lqina ḥta ḥaja f'l-emploi dyalek.");
            }


            System.out.println("\n(Enter 'R' or 'r' to return to the login page!)");
            while (!scanner.nextLine().equalsIgnoreCase("R")) {
                System.out.println("Enter 'R' or 'r' to return to the login page!");
            }
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(">>> Application  Running.");


        while (true) {
            System.out.println("\n===========================================");
            System.out.println("PAGE D'AUTHENTIFICATION");
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();


            User loggedInUser = authenticate(username, password);

            if (loggedInUser != null) {

                displayContent(loggedInUser, scanner);
            } else {
                System.out.println("\n[ERROR] Login failed. The username or password is incorrect.");
            }
        }

    }
}