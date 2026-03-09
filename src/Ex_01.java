import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
class User {
    private String username;
    private String password;
    private String role;
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public String getUsername() {
        return username;
    }
    public String getRole() {
        return role;
    }
    @Override
    public String toString() {
        return "User{username='" + username + "', role='" + role + "'}";
    }
}
public class Ex_01 {
    public static void main(String[] args) {
        // 1. Predicate - kiểm tra user có phải admin không
        Predicate<User> isAdmin = user -> user.getRole().equalsIgnoreCase("ADMIN");
        // 2. Function - chuyển User -> String (username)
        Function<User, String> getUsername = user -> user.getUsername();
        // 3. Consumer - in thông tin user
        Consumer<User> printUser = user -> System.out.println(user);
        // 4. Supplier - tạo user mặc định
        Supplier<User> defaultUser = () -> new User("guest", "123456", "USER");
        // Test
        User u1 = new User("huy", "123", "ADMIN");
        System.out.println("Is admin: " + isAdmin.test(u1));
        String name = getUsername.apply(u1);
        System.out.println("Username: " + name);
        printUser.accept(u1);
        User u2 = defaultUser.get();
        System.out.println("Default user: ");
        printUser.accept(u2);
    }
}
