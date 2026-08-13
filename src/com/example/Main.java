package com.example;
import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        UserRepository repository = new UserRepository();
        UserService service = new UserService(repository);

        while (true) {

            System.out.println("\n===== MOBILE USER MANAGEMENT =====");
            System.out.println("1. Create User");
            System.out.println("2. Update User");
            System.out.println("3. Delete User");
            System.out.println("4. Find User");
            System.out.println("5. Search Users");
            System.out.println("6. Sort Users by Name");
            System.out.println("7. Sort Users by Age");
            System.out.println("8. Filter Users");
            System.out.println("9. Paginate Users");
            System.out.println("10. Display All Users");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            try {

                switch (choice) {

                    case 1:
                        createUser(service);
                        break;

                    case 2:
                        updateUser(service);
                        break;

                    case 3:
                        deleteUser(service);
                        break;

                    case 4:
                        findUser(service);
                        break;

                    case 5:
                        searchUsers(service);
                        break;

                    case 6:
                        displayUsers(
                                service.sortByName()
                        );
                        break;

                    case 7:
                        displayUsers(
                                service.sortByAge()
                        );
                        break;

                    case 8:
                        filterUsers(service);
                        break;

                    case 9:
                        paginateUsers(service);
                        break;

                    case 10:
                        displayUsers(
                                service.getAllUsers()
                        );
                        break;

                    case 0:
                        System.out.println("Application closed.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    private static void createUser(UserService service) {

        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Status: ");
        String status = scanner.nextLine();

        User user =
                new User(id, name, email, age, status);

        service.createUser(user);

        System.out.println("User created successfully.");
    }

    private static void updateUser(UserService service) {

        System.out.print("Enter User ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter New Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Status: ");
        String status = scanner.nextLine();

        User user =
                new User(id, name, email, age, status);

        service.updateUser(user);

        System.out.println("User updated successfully.");
    }

    private static void deleteUser(UserService service) {

        System.out.print("Enter User ID: ");

        int id = Integer.parseInt(scanner.nextLine());

        service.deleteUser(id);

        System.out.println("User deleted successfully.");
    }

    private static void findUser(UserService service) {

        System.out.print("Enter User ID: ");

        int id = Integer.parseInt(scanner.nextLine());

        User user = service.findUser(id);

        if (user == null) {
            System.out.println("User not found.");
        } else {
            System.out.println(user);
        }
    }

    private static void searchUsers(UserService service) {

        System.out.print("Enter name or email: ");

        String keyword = scanner.nextLine();

        List<User> users =
                service.searchUsers(keyword);

        displayUsers(users);
    }

    private static void filterUsers(UserService service) {

        System.out.print("Enter status: ");

        String status = scanner.nextLine();

        List<User> users =
                service.filterUsersByStatus(status);

        displayUsers(users);
    }

    private static void paginateUsers(UserService service) {

        System.out.print("Enter page number: ");

        int page =
                Integer.parseInt(scanner.nextLine());

        System.out.print("Enter page size: ");

        int size =
                Integer.parseInt(scanner.nextLine());

        List<User> users =
                service.getUsersByPage(page, size);

        displayUsers(users);
    }

    private static void displayUsers(List<User> users) {

        if (users.isEmpty()) {

            System.out.println("No users found.");

            return;
        }

        for (User user : users) {
            System.out.println(user);
        }
    }
}