package com.example.myapplication.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.myapplication.database.dao.BudgetDao;
import com.example.myapplication.database.dao.CategoryDao;
import com.example.myapplication.database.dao.TransactionDao;
import com.example.myapplication.database.dao.UserDao;
import com.example.myapplication.database.entity.Budget;
import com.example.myapplication.database.entity.Category;
import com.example.myapplication.database.entity.Transaction;
import com.example.myapplication.database.entity.User;

@Database(entities = {User.class, Category.class, Transaction.class, Budget.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public abstract UserDao userDao();
    public abstract CategoryDao categoryDao();
    public abstract TransactionDao transactionDao();
    public abstract BudgetDao budgetDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "expense_manager_db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}