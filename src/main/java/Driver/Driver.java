package Driver;

import java.util.Scanner;
import Services.Services; // ✅ Correct import

public class Driver {

    public static void main(String[] args) {

        Services service = new Services(); // ✅ Correct class
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Student Management System");

        boolean flag = true;

        while (flag) {
            System.out.println("\nEnter 1 to SAVE student");
            System.out.println("Enter 2 to UPDATE student");
            System.out.println("Enter 3 to FETCH all students");
            System.out.println("Enter 4 to DELETE student");
            System.out.println("Enter 5 to CLOSE");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    int save = service.save();
                    if (save != 0) {
                        System.out.println("✅ Data saved successfully!");
                    } else {
                        System.out.println("❌ Data save failed.");
                    }
                    break;

                case 2:
                    int update = service.update();
                    if (update != 0) {
                        System.out.println("✅ Data updated successfully!");
                    } else {
                        System.out.println("❌ Data update failed.");
                    }
                    break;

                case 3:
                    service.fetch();
                    break;

                case 4:
                    int delete = service.delete();
                    if (delete != 0) {
                        System.out.println("✅ Data deleted successfully!");
                    } else {
                        System.out.println("❌ Data delete failed.");
                    }
                    break;

                case 5:
                    service.close();
                    flag = false; // Exit loop
                    System.out.println("👋 Exiting Student Management System...");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice! Please try again.");
                    break;
            }
        }

        sc.close();
    }
}
