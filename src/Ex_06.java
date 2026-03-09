class User {
    private String username;
    public User(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }

}
@FunctionalInterface
interface UserProcessor {

    String process(User u);

}
class UserUtils {

    public static String convertToUpperCase(User u) {
        return u.getUsername().toUpperCase();
    }

}
public class Ex_06 {
    public static void main(String[] args) {
        // Method Reference tới static method
        UserProcessor processor = UserUtils::convertToUpperCase;

        User user = new User("huy");

        String result = processor.process(user);

        System.out.println("Username sau khi xử lý: " + result);
    }
}
