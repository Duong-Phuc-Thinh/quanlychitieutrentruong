package com.example.myapplication;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.database.entity.Transaction;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {

    private List<Transaction> transactionList = new ArrayList<>();
    private List<Transaction> fullList = new ArrayList<>();

    public void setTransactions(List<Transaction> transactions) {
        this.transactionList = transactions;
        this.fullList = new ArrayList<>(transactions);
        notifyDataSetChanged();
    }

    public void filter(String query) {
        List<Transaction> filteredList = new ArrayList<>();

        for (Transaction item : fullList) {
            String note = item.getNote() == null ? "" : item.getNote();

            if (note.toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(item);
            }
        }

        transactionList = filteredList;
        notifyDataSetChanged();
    }

    public void filterByType(String type) {
        if (type.equalsIgnoreCase("all")) {
            transactionList = new ArrayList<>(fullList);
        } else {
            List<Transaction> filteredList = new ArrayList<>();

            for (Transaction item : fullList) {
                if (item.getType() != null && item.getType().equalsIgnoreCase(type)) {
                    filteredList.add(item);
                }
            }

            transactionList = filteredList;
        }

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);

        holder.tvNote.setText(transaction.getNote() == null ? "Không có ghi chú" : transaction.getNote());

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        holder.tvDate.setText(sdf.format(new Date(transaction.getDate())));

        if (transaction.getType() != null && transaction.getType().equalsIgnoreCase("income")) {
            holder.tvAmount.setText("+ " + String.format(Locale.getDefault(), "%,.0f", transaction.getAmount()) + "₫");
            holder.tvAmount.setTextColor(Color.parseColor("#006e1c"));
            holder.ivIcon.setImageResource(android.R.drawable.ic_input_add);
        } else {
            holder.tvAmount.setText("- " + String.format(Locale.getDefault(), "%,.0f", transaction.getAmount()) + "₫");
            holder.tvAmount.setTextColor(Color.parseColor("#ba1a1a"));
            holder.ivIcon.setImageResource(android.R.drawable.ic_delete);
        }
    }

    @Override
    public int getItemCount() {
        return transactionList == null ? 0 : transactionList.size();
    }

    static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView tvNote, tvDate, tvAmount;
        ImageView ivIcon;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNote = itemView.findViewById(R.id.tv_transaction_note);
            tvDate = itemView.findViewById(R.id.tv_transaction_date);
            tvAmount = itemView.findViewById(R.id.tv_transaction_amount);
            ivIcon = itemView.findViewById(R.id.iv_transaction_icon);
        }
    }
}