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

public class MainActivity3 extends AppCompatActivity {

    private EditText etFromCoin, etToCoin, etAmount;
    private Button btnQuery;
    private TextView tvResult;
    private ProgressBar progressBar;
    private final OkHttpClient client = new OkHttpClient();
    private final String API_KEY = "504c6f0713e06ae2977e2fa9d1cad90b"; // 替换为您的API密钥

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exchange_rate_inquiry);

        // 初始化视图
        etFromCoin = findViewById(R.id.etFromCoin);
        etToCoin = findViewById(R.id.etToCoin);
        etAmount = findViewById(R.id.etAmount);
        btnQuery = findViewById(R.id.btnQuery);
        tvResult = findViewById(R.id.tvResult);
        progressBar = findViewById(R.id.progressBar);

        // 设置查询按钮点击事件
        btnQuery.setOnClickListener(v -> {
            String fromCoin = etFromCoin.getText().toString().trim().toUpperCase();
            String toCoin = etToCoin.getText().toString().trim().toUpperCase();
            String amountStr = etAmount.getText().toString().trim();

            if (validateInput(fromCoin, toCoin, amountStr)) {
                queryExchangeRate(fromCoin, toCoin, amountStr);
            }
        });
    }

    private boolean validateInput(String from, String to, String amount) {
        if (from.isEmpty() || from.length() != 3) {
            showToast("请输入有效的3位来源货币代码");
            return false;
        }
        if (to.isEmpty() || to.length() != 3) {
            showToast("请输入有效的3位目标货币代码");
            return false;
        }
        if (amount.isEmpty() || Double.parseDouble(amount) <= 0) {
            showToast("请输入有效的金额");
            return false;
        }
        return true;
    }

    private void queryExchangeRate(String fromCoin, String toCoin, String amount) {
        progressBar.setVisibility(View.VISIBLE);
        tvResult.setText("");

        // 构建请求URL
        HttpUrl url = HttpUrl.parse("https://apis.tianapi.com/fxrate/index").newBuilder()
                .addQueryParameter("key", API_KEY)
                .addQueryParameter("fromcoin", fromCoin)
                .addQueryParameter("tocoin", toCoin)
                .addQueryParameter("money", amount)
                .build();

        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    tvResult.setText("查询失败: " + e.getMessage());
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
                                    "%s %s = %s %s\n\n汇率: 1 %s = %s %s",
                                    amount,
                                    fromCoin,
                                    result.getString("money"),
                                    toCoin,
                                    fromCoin,
                                    String.format("%.6f", Double.parseDouble(result.getString("money")) / Double.parseDouble(amount)),
                                    toCoin
                            );
                            tvResult.setText(displayText);
                        } else {
                            tvResult.setText("查询失败: " + json.getString("msg"));
                        }
                    } catch (JSONException | NumberFormatException e) {
                        tvResult.setText("解析响应数据失败");
                    }
                });
            }
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}