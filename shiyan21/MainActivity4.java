package com.example.shiyan21;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

public class MainActivity4 extends AppCompatActivity {

    private   String username = "";
    private String password = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);


        EditText text_username=findViewById(R.id.edit_username);
        EditText text_password=findViewById(R.id.edit_password);
        Button login_button=findViewById(R.id.bt_login);
        Button register_button = findViewById(R.id.bt_register);

        login_button.setOnClickListener(v -> {
            username = text_username.getText().toString();
            password=text_password.getText().toString();
            CheckLogin(username,password);

        });

        register_button.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity4.this, MainActivity5.class);
            startActivity(intent);
        });
    }

    private void CheckLogin(String username,String password) {


        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10,TimeUnit.SECONDS)
                .writeTimeout(10,TimeUnit.SECONDS)
                .build();
        FormBody.Builder formbuilder = new FormBody.Builder();
        formbuilder.add("username", username);
        formbuilder.add("password", password);
        RequestBody formBody=formbuilder.build();
        final Request request = new Request.Builder()
                .url("https://weixin.zxht.top/test/login.do").post(formBody).build();
        Call call = okHttpClient.newCall(request);
        //异步请求
        call.enqueue(new Callback()
        {
            @Override
            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
                String s = response.body().string();
                Log.d("MainActivity","return value:"+s);
                try {
                    JSONObject object = new JSONObject(s);
                    if(object.getString("result").equals("success")) {
                        Intent intent = new Intent(MainActivity4.this,MainActivity2.class);
                        startActivity(intent);
                        MainActivity4.this.finish();

                    }else  if(object.getString("result").equals("fail")) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast toast= Toast.makeText(MainActivity4.this, "登录失败", Toast.LENGTH_SHORT);
                                toast.show();
                            }
                        });
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast toast = Toast.makeText(MainActivity4.this, "网络连接失败", Toast.LENGTH_SHORT);
                        toast.show();
                    }
                });
            } //请求失败执行的方法

        });
    }


}