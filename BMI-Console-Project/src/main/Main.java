package main;

import service.BMIService;
import model.BMIRecord;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BMIService service = new BMIService();

        while (true) {
            System.out.println("\n==== BMI CONSOLE APPLICATION ====");
            System.out.println("1. Calculate BMI");
            System.out.println("2. View All Records");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Height (meters): ");
                    double height = sc.nextDouble();

                    System.out.print("Enter Weight (kg): ");
                    double weight = sc.nextDouble();

                    double bmi = service.calculateBMI(height, weight);
                    String category = service.getCategory(bmi);

                    System.out.println("BMI = " + bmi);
                    System.out.println("Category = " + category);

                    BMIRecord record = new BMIRecord(name, height, weight, bmi, category);
                    service.saveRecord(record);
                    break;

                case 2:
                    service.showAllRecords();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
