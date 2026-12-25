package task2;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();

        userService.register(false, false);
        userService.register(true, false);
        userService.register(false, true);
    }
}
