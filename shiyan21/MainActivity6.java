package com.example.shiyan21;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.grade);
        Button confirm =findViewById(R.id.confirm);
        Intent intent =getIntent();
        confirm.setOnClickListener(v -> {
            Bundle bundle=new Bundle();
            RadioGroup citychoice=findViewById(R.id.city_group);
            int selectedId =citychoice.getCheckedRadioButtonId();
            if (selectedId != -1) { // 确保有RadioButton被选中
                RadioButton selectedRadioButton = findViewById(selectedId);
                String city = (String) selectedRadioButton.getText(); // 获取选中的文本
                bundle.putString("city",city);
            }
            intent.putExtras(bundle);
            setResult(0x11,intent);
            finish();
        });
    }
}