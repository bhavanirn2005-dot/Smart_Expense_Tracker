package com.expensetracker.service;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;

import java.util.List;

public class ExpenseService {

    ExpenseDAO dao = new ExpenseDAO();

    public void addExpense(Expense expense) {
        dao.addExpense(expense);
    }

    public List<Expense> viewExpenses() {
        return dao.getAllExpenses();
    }

    public void deleteExpense(int id) {
        dao.deleteExpense(id);
    }

}