public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        manager.addUser(new User("Dias", "dias@example.com", "Admin"));
        manager.addUser(new User("Ali", "ali@example.com", "User"));

        manager.updateUser("ali@example.com", "Alibek", "Editor");
        manager.removeUser("dias@example.com");

        for (User u : manager.getUsers()) {
            System.out.println(u.name + " - " + u.email + " - " + u.role);
        }
    }
}