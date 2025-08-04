package com.example.shiyan21;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import okhttp3.*;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private EditText cityInput;
    private Button queryButton;
    private TextView resultText;
    private ProgressBar progressBar;
    private final OkHttpClient client = new OkHttpClient();
    private final String API_KEY = "504c6f0713e06ae2977e2fa9d1cad90b";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.time_inquiry);

        cityInput = findViewById(R.id.cityInput);
        queryButton = findViewById(R.id.queryButton);
        resultText = findViewById(R.id.resultText);
        progressBar = findViewById(R.id.progressBar);

        queryButton.setOnClickListener(v -> {
            String city = cityInput.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "请输入城市名称", Toast.LENGTH_SHORT).show();
            } else {
                queryWorldTime(city);
            }
        });
    }

    private void queryWorldTime(String city) {
        progressBar.setVisibility(View.VISIBLE);
        resultText.setText("");

        // 构建请求URL
        HttpUrl url = HttpUrl.parse("https://apis.tianapi.com/worldtime/index").newBuilder()
                .addQueryParameter("key", API_KEY)
                .addQueryParameter("city", city)
                .build();

        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    resultText.setText("查询失败: " + e.getMessage());
                });
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String responseData = response.body().string();
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    try {
                        JSONObject json = new JSONObject(responseData);
                        if (json.getInt("code") == 200) {
                            JSONObject result = json.getJSONObject("result");
                            String displayText = String.format(
                                    "城市: %s\n国家: %s\n时区: %s\n当前时间: %s\n星期: %s\n时间戳: %d",
                                    result.getString("city"),
                                    result.getString("country"),
                                    result.getString("timeZone"),
                                    result.getString("strtime"),
                                    result.getString("week"),
                                    result.getLong("timestamp")
                            );
                            resultText.setText(displayText);
                        } else {
                            resultText.setText("查询失败: " + json.getString("msg"));
                        }
                    } catch (JSONException e) {
                        resultText.setText("解析响应数据失败");
                    }
                });
            }
        });
    }
}