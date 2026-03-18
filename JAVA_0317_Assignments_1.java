import java.util.ArrayList;
import java.util.Scanner;

// 自定義例外：登入失敗 [cite: 121]
class LoginFailedException extends Exception {
    public LoginFailedException(String message) {
        super(message);
    }
}

// 自定義例外：帳號已存在
class UserAlreadyExistsException extends Exception {
    public UserAlreadyExistsException(String message) {
        super(message);
    }
}

// 基礎類別 (展示繼承與 protected) [cite: 46, 47]
abstract class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }
    
    // 抽象方法，強制子類別實作多型
    public abstract void showRoleInfo();
}

// User 類別繼承 Person (展示封裝) [cite: 36, 37, 38, 49]
class User extends Person {
    private String username;
    private String password;

    public User(String name, String username, String password) {
        super(name); // 呼叫父類別建構子 [cite: 57, 59]
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username; // 封裝：提供 getter [cite: 39, 40]
    }

    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    @Override
    public void showRoleInfo() {
        System.out.println("Role: Standard User | Name: " + this.name);
    }
}

// AdminUser 類別繼承 User (展示多型) [cite: 61, 63]
class AdminUser extends User {
    public AdminUser(String name, String username, String password) {
        super(name, username, password);
    }

    @Override
    public void showRoleInfo() {
        System.out.println("Role: [ADMINISTRATOR] | Name: " + this.name);
    }
}

// 主程式
public class JAVA_0317_Assignments_1 {
    // 使用 ArrayList 儲存多個使用者 [cite: 71, 73]
    private static ArrayList<User> userDatabase = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 預設建立一個管理員帳號
        userDatabase.add(new AdminUser("System Admin", "admin", "admin123"));

        boolean isRunning = true;
        System.out.println("=== Welcome to the Advanced Terminal Login System ===");

        while (isRunning) {
            System.out.println("\n1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Please enter your choice: ");
            
            String choice = scanner.nextLine();

            // 流程控制 [cite: 86]
            switch (choice) {
                case "1":
                    handleLogin();
                    break;
                case "2":
                    handleRegister();
                    break;
                case "3":
                    System.out.println("System shutting down. Goodbye!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void handleRegister() {
        System.out.println("\n--- Register New Account ---");
        System.out.print("Enter Real Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        try {
            // 檢查帳號是否重複
            for (User u : userDatabase) {
                if (u.getUsername().equals(username)) {
                    throw new UserAlreadyExistsException("Registration Failed: Username '" + username + "' is already taken.");
                }
            }
            // 註冊成功，加入 ArrayList [cite: 72]
            userDatabase.add(new User(name, username, password));
            System.out.println("Registration Successful! You can now login.");
            
        } catch (UserAlreadyExistsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // finally 一定會執行，用於提示操作結束 [cite: 112, 116]
            System.out.println("[System: Registration process completed]");
        }
    }

    private static void handleLogin() {
        System.out.println("\n--- User Login ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        // 完整例外處理 [cite: 107]
        try {
            User loggedInUser = authenticate(username, password);
            System.out.println("\nLogin Successful!");
            System.out.println("Welcome back, " + loggedInUser.name);
            loggedInUser.showRoleInfo(); // 展現多型 [cite: 130]
            
        } catch (LoginFailedException e) {
            System.out.println("Error: " + e.getMessage()); // 捕捉並處理執行錯誤 [cite: 104, 137]
        } finally {
            System.out.println("[System: Login attempt logged]");
        }
    }

    // 拋出例外的登入驗證方法 [cite: 117, 121]
    private static User authenticate(String username, String password) throws LoginFailedException {
        for (User u : userDatabase) {
            if (u.getUsername().equals(username)) {
                if (u.checkPassword(password)) {
                    return u;
                } else {
                    // 密碼錯誤拋出例外 [cite: 122, 123, 125]
                    throw new LoginFailedException("Incorrect password.");
                }
            }
        }
        // 找不到帳號拋出例外
        throw new LoginFailedException("Username not found.");
    }
}