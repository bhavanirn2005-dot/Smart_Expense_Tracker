package com.expensetracker.main;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class ExpenseTrackerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseService service = new ExpenseService();

        while (true) {

            System.out.println("\n==== SMART EXPENSE TRACKER ====");
            System.out.println("1 Add Expense");
            System.out.println("2 View Expenses");
            System.out.println("3 Delete Expense");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.println("Enter Title");
                    String title = sc.nextLine();

                    System.out.println("Enter Amount");
                    double amount = sc.nextDouble();

                    sc.nextLine();

                    System.out.println("Enter Category");
                    String category = sc.nextLine();

                    System.out.println("Enter Date (yyyy-mm-dd)");
                    String date = sc.next();

                    Expense expense = new Expense(
                            title,
                            amount,
                            category,
                            Date.valueOf(date)
                    );

                    service.addExpense(expense);

                    break;

                case 2:

                    List<Expense> list = service.viewExpenses();

                    for (Expense e : list) {

                        System.out.println(
                                e.getTitle() + " | " +
                                e.getAmount() + " | " +
                                e.getCategory() + " | " +
                                e.getExpenseDate()
                        );

                    }

                    break;

                case 3:

                    System.out.println("Enter Expense ID");

                    int id = sc.nextInt();

                    service.deleteExpense(id);

                    break;

                case 4:

                    System.exit(0);

            }

        }

    }
}