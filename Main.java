import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        ArrayList<Customer> customers = new ArrayList<>();

        Owner owner = new Owner(20240716, "Youssef", "1234");

        while (true) {
            System.out.println("\nLogin as:");
            System.out.println("1. Owner");
            System.out.println("2. Customer");
            System.out.println("3. Exit Program");

            int role = sc.nextInt();

            if (role == 3) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (role == 1 && owner.login(id, password)) {

                System.out.println("Owner Login Successful!");

                boolean logout = false;
                while (!logout) {
                    System.out.println("\n1. Add Book");
                    System.out.println("2. Display Books");
                    System.out.println("3. Create Customer");
                    System.out.println("4. Display Customers");
                    System.out.println("5. Logout");

                    int choice = sc.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter Book ID: ");
                            int bookId = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Title: ");
                            String title = sc.nextLine();
                            System.out.print("Enter Author: ");
                            String author = sc.nextLine();

                            owner.addBook(library, new Book(bookId, title, author));
                            break;

                        case 2:
                            library.displayBooks();
                            break;

                        case 3:
                            System.out.print("Enter Customer ID: ");
                            int customerId = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Customer Name: ");
                            String customerName = sc.nextLine();
                            System.out.print("Enter Customer Password: ");
                            String customerPassword = sc.nextLine();

                            customers.add(new Customer(customerId, customerName, customerPassword));
                            System.out.println("Customer created successfully!");
                            break;

                        case 4:
                            if (customers.isEmpty()) {
                                System.out.println("No customers registered.");
                            } else {
                                System.out.println("Registered Customers:");
                                for (Customer c : customers) {
                                    System.out.println("ID: " + c.id + " - Name: " + c.name);
                                }
                            }
                            break;

                        case 5:
                            System.out.println("Logging out...");
                            logout = true;
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }
                }

            } else if (role == 2) {

                Customer loggedInCustomer = null;
                for (Customer c : customers) {
                    if (c.login(id, password)) {
                        loggedInCustomer = c;
                        break;
                    }
                }

                if (loggedInCustomer != null) {
                    System.out.println("Customer Login Successful!");

                    boolean logout = false;
                    while (!logout) {
                        System.out.println("\n1. Borrow Book");
                        System.out.println("2. Return Book");
                        System.out.println("3. Display Books");
                        System.out.println("4. Logout");

                        int choice = sc.nextInt();

                        switch (choice) {
                            case 1:
                                System.out.print("Enter Book ID: ");
                                int borrowId = sc.nextInt();
                                loggedInCustomer.borrowBook(library, borrowId);
                                break;

                            case 2:
                                System.out.print("Enter Book ID: ");
                                int returnId = sc.nextInt();
                                loggedInCustomer.returnBook(library, returnId);
                                break;

                            case 3:
                                library.displayBooks();
                                break;

                            case 4:
                                System.out.println("Logging out...");
                                logout = true;
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }
                    }
                } else {
                    System.out.println("Invalid Login!");
                }

            } else {
                System.out.println("Invalid Login!");
            }
        }
        sc.close();
    }
}
