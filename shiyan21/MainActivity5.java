package com.example.shiyan21;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);
        EditText text_username=findViewById(R.id.edit_username);
        EditText text_password=findViewById(R.id.edit_password);
        EditText text_repassword=findViewById(R.id.edit_repassword);
        Button reg_button=findViewById(R.id.bt_reg);
        Button bt_city = findViewById(R.id.bt_city);
        EditText text_city = findViewById(R.id.edit_city);


        TextView tvHometownValue = findViewById(R.id.tv_hometown_value);
        tvHometownValue.setOnClickListener(v -> {
            // 弹出籍贯选择对话框
            String[] cities = {"北京", "天津", "上海", "重庆",
                    "河北", "山西", "辽宁", "吉林", "黑龙江",
                    "江苏", "浙江", "安徽", "福建", "江西", "山东",
                    "河南", "湖北", "湖南", "广东", "海南",
                    "四川", "贵州", "云南", "陕西", "甘肃",
                    "青海", "台湾",
                    "内蒙古", "广西", "西藏", "宁夏", "新疆",
                    "香港", "澳门"}; // 示例数据
            new AlertDialog.Builder(this)
                    .setTitle("选择籍贯")
                    .setItems(cities, (dialog, which) -> {
                        tvHometownValue.setText(cities[which]);
                    })
                    .show();
        });

        ActivityResultLauncher<Intent> lancher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            Intent intent = result.getData();
            if (result.getResultCode() == 0x11) {
                Bundle bundle = intent.getExtras();
                String city = bundle.getString("city");
                text_city.setText(city);
            }

        });












        reg_button.setOnClickListener(v -> {
            String password=text_password.getText().toString();
            String repassword=text_repassword.getText().toString();
            if(!password.equals(repassword)){
                Toast.makeText(this,"两次密码不一致", Toast.LENGTH_SHORT).show();
            }
            else {
                StringBuffer buff=new StringBuffer();
                String username=text_username.getText().toString();
                buff.append("姓名:"+username+"\n");
                RadioGroup sexchoice=findViewById(R.id.sex_group);
                int selectedId =sexchoice.getCheckedRadioButtonId();
                if (selectedId != -1) { // 确保有RadioButton被选中
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String sex = (String) selectedRadioButton.getText(); // 获取选中的文本
                    buff.append("性别:"+sex+"\n");
                }
                CheckBox ck_book=findViewById(R.id.ck_book);
                CheckBox ck_sport=findViewById(R.id.ck_sport);
                CheckBox ck_music=findViewById(R.id.ck_music);
                buff.append("爱好:");
                if(ck_book.isChecked())
                    buff.append(ck_book.getText());
                if(ck_sport.isChecked())
                    buff.append(ck_sport.getText());
                if(ck_music.isChecked())
                    buff.append(ck_music.getText());


                String hometown = tvHometownValue.getText().toString();
                if(!hometown.isEmpty() && !hometown.equals("请选择籍贯")) {
                    buff.append("\n籍贯:" + hometown + "\n");
                } else {
                    buff.append("籍贯: 未选择\n");
                }

                String city = text_city.getText().toString();
                if (!city.isEmpty()) {
                    buff.append("年级: " + city + "\n");
                } else {
                    buff.append("年级: 未选择\n");
                }



                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("注册信息")
                        .setMessage(buff.toString())
                        .setPositiveButton("确定", (dialog, id) -> {
                            // 用户点击确定按钮后的操作
                            Intent intent = new Intent(MainActivity5.this, MainActivity4.class);
                            startActivity(intent);
                        })
                        .setNegativeButton("取消", (dialog, id) -> {
                            // 用户点击取消按钮后的操作
                        });

                AlertDialog dialog = builder.create();
                dialog.show();
            }

        });

        bt_city.setOnClickListener(v -> {

            lancher.launch(new Intent(this, MainActivity6.class));

        });
    }
}