package com.learningportal.client;

import com.learningportal.component.BasicCourse;
import com.learningportal.component.Course;
import com.learningportal.decorator.CertificationDecorator;
import com.learningportal.decorator.MentorSupportDecorator;
import com.learningportal.decorator.QuizDecorator;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The client application that demonstrates the Decorator Pattern.
 * It allows a user to dynamically build a course with various add-ons.
 */
public class LearningApp {

    public static void main(String[] args) {
        // Use try-with-resources to automatically close the Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            
            // Start with a base course
            Course myCourse = new BasicCourse();
            
            System.out.println("Welcome to the Online Learning Portal!");
            System.out.println("You have subscribed to the Basic Course.");

            int choice = 0;
            while (choice != 4) {
                System.out.println("\n--- Current Course ---");
                System.out.printf("Description: %s\n", myCourse.getDescription());
                System.out.printf("Cost: $%.2f\n", myCourse.getCost());
                System.out.println("----------------------\n");

                System.out.println("Add features to your course:");
                System.out.println("1. Add Quizzes ($25.00)");
                System.out.println("2. Add Certificate ($50.00)");
                System.out.println("3. Add Mentor Support ($75.00)");
                System.out.println("4. Finalize Subscription");
                System.out.print("Enter your choice: ");

                try {
                    choice = scanner.nextInt();

                    // *** MODIFICATION: Converted to a switch expression ***
                    myCourse = switch (choice) {
                        case 1 -> {
                            System.out.println("-> Quizzes added!");
                            // Yield the newly decorated course object
                            yield new QuizDecorator(myCourse);
                        }
                        case 2 -> {
                            System.out.println("-> Certificate added!");
                            yield new CertificationDecorator(myCourse);
                        }
                        case 3 -> {
                            System.out.println("-> Mentor Support added!");
                            yield new MentorSupportDecorator(myCourse);
                        }
                        case 4 -> {
                            System.out.println("\nSubscription finalized. Thank you!");
                            // In this case, no change is made, so we yield the existing course
                            yield myCourse;
                        }
                        default -> {
                            System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                            // No change is made for an invalid choice either
                            yield myCourse;
                        }
                    };
                } catch (InputMismatchException e) {
                    System.out.println("Error: Invalid input. Please enter a number.");
                    scanner.next(); // Clear the invalid input from the scanner buffer
                    choice = 0; // Reset choice to continue the loop
                }
            }

            System.out.println("\n========== YOUR FINAL SUBSCRIPTION ==========");
            System.out.printf("Final Description: %s\n", myCourse.getDescription());
            System.out.printf("Total Cost: $%.2f\n", myCourse.getCost());
            System.out.println("=============================================");

        } // Scanner is automatically closed here
    }
}
