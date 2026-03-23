package com.expensetracker.dao;

import com.expensetracker.model.Expense;
import com.expensetracker.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public void addExpense(Expense expense) {

        String sql = "INSERT INTO expenses(title,amount,category,expense_date) VALUES(?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, expense.getTitle());
            ps.setDouble(2, expense.getAmount());
            ps.setString(3, expense.getCategory());
            ps.setDate(4, expense.getExpenseDate());

            ps.executeUpdate();

            System.out.println("Expense Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public List<Expense> getAllExpenses() {

        List<Expense> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM expenses");

            while (rs.next()) {

                Expense e = new Expense();

                e.setId(rs.getInt("id"));

                list.add(new Expense(
                        rs.getString("title"),
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getDate("expense_date")
                ));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

    public void deleteExpense(int id) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM expenses WHERE id=?"
            );

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Expense Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}