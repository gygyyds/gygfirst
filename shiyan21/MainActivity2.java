package com.example.shiyan21;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_menu);

        // 时间查询按钮
        findViewById(R.id.btn_time_query).setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });

        // 汇率查询按钮（您问的代码）
        findViewById(R.id.btn_currency_query).setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity3.class));
        });
    }
}