interface UserActions {
    default void logActivity(String activity) {
        System.out.println("User action: " + activity);
    }
}
interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("Admin action: " + activity);
    }
}
class SuperAdmin implements UserActions, AdminActions {

    @Override
    public void logActivity(String activity) {
        // chọn dùng method của AdminActions
        AdminActions.super.logActivity(activity);
        UserActions.super.logActivity(activity);
    }

}
public class Ex_05 {
    public static void main(String[] args) {
        SuperAdmin admin = new SuperAdmin();
        admin.logActivity("Delete user");
    }
}
