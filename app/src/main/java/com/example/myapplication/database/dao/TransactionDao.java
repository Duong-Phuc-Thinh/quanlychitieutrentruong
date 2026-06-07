package com.example.myapplication.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.myapplication.database.entity.Transaction;
import com.example.myapplication.database.model.CategoryStats;
import com.example.myapplication.database.model.MonthlyStats;

import java.util.List;

@Dao
public interface TransactionDao {

    @Insert
    void insert(Transaction transaction);

    @Update
    void update(Transaction transaction);

    @Delete
    void delete(Transaction transaction);

    @Query("SELECT * FROM transactions WHERE userId = :userId ORDER BY date DESC")
    LiveData<List<Transaction>> getTransactionsByUser(int userId);

    @Query("SELECT * FROM transactions WHERE userId = :userId AND type = :type ORDER BY date DESC")
    LiveData<List<Transaction>> getTransactionsByType(int userId, String type);

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'income'")
    LiveData<Double> getTotalIncome(int userId);

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'expense'")
    LiveData<Double> getTotalExpense(int userId);

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'income' AND date BETWEEN :start AND :end")
    LiveData<Double> getTotalIncomeRange(int userId, long start, long end);

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'expense' AND date BETWEEN :start AND :end")
    LiveData<Double> getTotalExpenseRange(int userId, long start, long end);

    @Query("SELECT c.name as categoryName, SUM(t.amount) as totalAmount " +
            "FROM transactions t JOIN categories c ON t.categoryId = c.id " +
            "WHERE t.userId = :userId AND t.type = 'expense' AND t.date BETWEEN :start AND :end " +
            "GROUP BY t.categoryId")
    LiveData<List<CategoryStats>> getExpenseByCategory(int userId, long start, long end);

    @Query("SELECT strftime('%m', date / 1000, 'unixepoch') as month, " +
            "SUM(CASE WHEN type = 'income' THEN amount ELSE 0 END) as totalIncome, " +
            "SUM(CASE WHEN type = 'expense' THEN amount ELSE 0 END) as totalExpense " +
            "FROM transactions WHERE userId = :userId AND date >= :start " +
            "GROUP BY month ORDER BY month ASC")
    LiveData<List<MonthlyStats>> getMonthlyStats(int userId, long start);
}