package com.webrunner;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ServerConfigActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "WebRunnerPrefs";
    private static final String KEY_SERVER_URL = "server_url";
    private static final String DEFAULT_URL = "http://10.0.2.2:5000";

    private EditText editServerUrl;
    private Button btnSave;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_server_config);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("服务器设置");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        editServerUrl = findViewById(R.id.edit_server_url);
        btnSave = findViewById(R.id.btn_save);
        btnReset = findViewById(R.id.btn_reset);

        // Load current setting
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String currentUrl = prefs.getString(KEY_SERVER_URL, DEFAULT_URL);
        editServerUrl.setText(currentUrl);

        btnSave.setOnClickListener(v -> saveSettings());
        btnReset.setOnClickListener(v -> editServerUrl.setText(DEFAULT_URL));
    }

    private void saveSettings() {
        String url = editServerUrl.getText().toString().trim();

        if (TextUtils.isEmpty(url)) {
            Toast.makeText(this, "请输入服务器地址", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            Toast.makeText(this, "地址必须以 http:// 或 https:// 开头", Toast.LENGTH_SHORT).show();
            return;
        }

        // Remove trailing slash
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_SERVER_URL, url);
        editor.apply();

        Toast.makeText(this, "设置已保存，返回首页生效", Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
