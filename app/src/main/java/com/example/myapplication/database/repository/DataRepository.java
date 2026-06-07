package com.example.myapplication.database.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.myapplication.database.AppDatabase;
import com.example.myapplication.database.dao.BudgetDao;
import com.example.myapplication.database.dao.CategoryDao;
import com.example.myapplication.database.dao.TransactionDao;
import com.example.myapplication.database.dao.UserDao;
import com.example.myapplication.database.entity.Budget;
import com.example.myapplication.database.entity.Category;
import com.example.myapplication.database.entity.Transaction;
import com.example.myapplication.database.entity.User;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DataRepository {
    private final UserDao userDao;
    private final CategoryDao categoryDao;
    private final TransactionDao transactionDao;
    private final BudgetDao budgetDao;
    private final ExecutorService executorService;

    public DataRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        userDao = db.userDao();
        categoryDao = db.categoryDao();
        transactionDao = db.transactionDao();
        budgetDao = db.budgetDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    // User operations
    public void insertUser(User user) {
        executorService.execute(() -> userDao.insert(user));
    }

    public User login(String email, String password) {
        // This is a synchronous call, should be called from background thread or use a Callback
        return userDao.login(email, password);
    }

    // Category operations
    public void insertCategory(Category category) {
        executorService.execute(() -> categoryDao.insert(category));
    }

    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    public LiveData<List<Category>> getCategoriesByType(String type) {
        return categoryDao.getCategoriesByType(type);
    }

    // Transaction operations
    public void insertTransaction(Transaction transaction) {
        executorService.execute(() -> transactionDao.insert(transaction));
    }

    public LiveData<List<Transaction>> getTransactionsByUser(int userId) {
        return transactionDao.getTransactionsByUser(userId);
    }

    public LiveData<Double> getTotalIncome(int userId) {
        return transactionDao.getTotalIncome(userId);
    }

    public LiveData<Double> getTotalExpense(int userId) {
        return transactionDao.getTotalExpense(userId);
    }

    // Budget operations
    public void insertBudget(Budget budget) {
        executorService.execute(() -> budgetDao.insert(budget));
    }

    public LiveData<List<Budget>> getBudgetsByMonth(int userId, int month, int year) {
        return budgetDao.getBudgetsByMonth(userId, month, year);
    }
}