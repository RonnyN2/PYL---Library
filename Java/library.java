/* ============================================================================
 * File:        Library.java
 * Project:     Library Management - Programming & Computational Languages 1
 * Layer:       Application (Organizational: Library Area)
 * Author:      Ronny Almeida <stevenalmeida162@gmail.com>
 * Created:     2026-12-23
 * Version:     1.0.0
 *
 * Description:
 *   Entry point for managing library loans, overdue fees, and basic reports
 *   using console input (Scanner) and object-oriented structures.
 *
 * Credits / References:
 *   - Course guidelines: Programming and Computational Languages 1
 *   - Fee rules: 8-day loan period; sample overdue tiers (see docs/rules.md)
 * ============================================================================ */
import java.util.Scanner;

public class library {
    static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        Student studentObj = new Student();
        Loan loanObj = new Loan();
        Report reportObj = new Report();
        int option;

        do {
            studentObj.collectData();
            loanObj.processLoan(reportObj);
            System.out.println("Register another loan? 1 (Yes) / 0 (No)");
            option = keyboard.nextInt();
        } while (option == 1);

        reportObj.printReport();
    }

    static class Student {
        static int id;
        static String name;

        void collectData() {
            System.out.println("Enter your ID: ");
            id = keyboard.nextInt();
            System.out.println("Enter your first name: ");
            name = keyboard.next();
            keyboard.nextLine();
        }
    }

    static class Loan {
        int bookCode;
        int loanDays;
        int setbackDays;
        int fine;

        void processLoan(Report reportObj) {
            entrance();
            process(reportObj);
            exit();
        }

        void entrance() {
            System.out.println("Enter book code: ");
            bookCode = keyboard.nextInt();
            System.out.println("How many days have you had the book?: ");
            loanDays = keyboard.nextInt();
            while (loanDays < 0) {
                System.out.println("It cannot be negative. Try again: ");
                loanDays = keyboard.nextInt();
            }
        }

        void process(Report reportObj) {
            fine = 0;
            setbackDays = 0;

            if (loanDays > 8) {
                setbackDays = loanDays - 8;
                for (int i = 1; i <= setbackDays; i++) {
                    if (i <= 5) {
                        fine += 1000;
                    } else {
                        fine += 2000;
                    }
                }
            }
            reportObj.accumulate(fine);
        }

        void exit() {
            System.out.println("Student: " + Student.name + " - CC " + Student.id);
            System.out.println("Book: " + bookCode);
            System.out.println("Setback days: " + setbackDays);
            System.out.println("Fine: $" + fine);
        }
    }

    static class Report {
        int totalLoans = 0;
        int totalLate = 0;
        int totalFines = 0;

        void accumulate(int value) {
            totalLoans++;
            totalFines += value;
            if (value > 0) {
                totalLate++;
            }
        }

        void printReport() {
            System.out.println("--------- REPORT DAY --------");
            System.out.println("Registered Loans: " + totalLoans);
            System.out.println("Late Returns: " + totalLate);
            System.out.println("Total Fines: " + totalFines);
            int latePercent = (totalLoans == 0) ? 0 : (totalLate * 100 / totalLoans);
            System.out.println("Late Percent: " + latePercent + "%");
        }
    }
}