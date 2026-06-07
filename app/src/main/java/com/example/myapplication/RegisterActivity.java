package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        ImageView ivBack = findViewById(R.id.iv_back);
        TextView tvLoginBack = findViewById(R.id.tv_login_link);

        View.OnClickListener goBack = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        };

        ivBack.setOnClickListener(goBack);
        tvLoginBack.setOnClickListener(goBack);
    }
}