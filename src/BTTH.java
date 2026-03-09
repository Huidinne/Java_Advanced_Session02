import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.List;
interface IUserAccount {

    // phương thức trừu tượng
    String getRole();

    // default method kiểm tra quyền truy cập
    default boolean checkAccess() {
        return "ADMIN".equals(getRole());
    }

    // static method kiểm tra username hợp lệ
    static boolean isStandardLength(String username) {
        return username != null && username.length() > 5;
    }
}
class User implements IUserAccount {

    private String username;
    private String email;
    private String role;
    private String status;

    // Constructor rỗng (để dùng Constructor Reference)
    public User() {
    }

    // Constructor đầy đủ (dễ tạo dữ liệu)
    public User(String username, String email, String role, String status) {
        this.username = username;
        this.email = email;
        this.role = role;
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}


class UserManagement {

    // 1. Supplier tạo User (Constructor Reference)
    public static Supplier<User> userSupplier = User::new;

    // 2. Predicate kiểm tra status ACTIVE
    public static Predicate<User> isActiveUser =
            user -> "ACTIVE".equals(user.getStatus());

    // 3. Function lấy email
    public static Function<User, String> getEmailFunction =
            user -> user.getEmail();

}


public class BTTH {

    public static void main(String[] args) {

        // 1. Tạo User bằng Supplier
        User user = UserManagement.userSupplier.get();

        // tạo user mẫu
        User u1 = new User("admin01", "admin@gmail.com", "ADMIN", "ACTIVE");
        User u2 = new User("user001", "user1@gmail.com", "USER", "ACTIVE");
        User u3 = new User("guest01", "guest@gmail.com", "USER", "INACTIVE");
        User u4 = new User("staff01", "staff@gmail.com", "ADMIN", "ACTIVE");

        // 2. Kiểm tra username hợp lệ
        String username = u1.getUsername();
        boolean valid = IUserAccount.isStandardLength(username);
        System.out.println("Username hợp lệ: " + valid);

        // 3. Lấy email bằng Function
        String email = UserManagement.getEmailFunction.apply(u1);
        System.out.println("Email của user: " + email);

        // 4. Tạo danh sách User
        List<User> users = new ArrayList<>();

        users.add(u1);
        users.add(u2);
        users.add(u3);
        users.add(u4);

        // 5. In danh sách
        System.out.println("\nDanh sách user:");
        users.forEach(System.out::println);

    }
}
