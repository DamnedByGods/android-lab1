package com.example.activitylifecycledemo;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LifecycleLab1";
    private TextView tvCurrentState;
    private TextView tvLogHistory;

    private void logEvent(String methodName, String description) {
        String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        String message = "[" + time + "] " + methodName + "() — " + description;

        Log.d(TAG, message);

        if (tvCurrentState != null && tvLogHistory != null) {
            tvCurrentState.setText("Последний метод: " + methodName + "()");
            tvLogHistory.append(message + "\n");
        }
        Toast.makeText(this, methodName + "()", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCurrentState = findViewById(R.id.tvCurrentState);
        tvLogHistory = findViewById(R.id.tvLogHistory);

        Button btnClear = findViewById(R.id.btnClear);
        Button btnFinish = findViewById(R.id.btnFinish);

        btnClear.setOnClickListener(v -> tvLogHistory.setText(""));
        btnFinish.setOnClickListener(v -> finish());

        logEvent("onCreate", "Активность создана в памяти");
    }

    @Override
    protected void onStart() {
        super.onStart();
        logEvent("onStart", "Активность становится видимой");
    }

    @Override
    protected void onResume() {
        super.onResume();
        logEvent("onResume", "Активность в фокусе, доступна пользователю");
    }

    @Override
    protected void onPause() {
        super.onPause();
        logEvent("onPause", "Активность теряет фокус");
    }

    @Override
    protected void onStop() {
        super.onStop();
        logEvent("onStop", "Активность полностью скрыта");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        logEvent("onRestart", "Возврат к остановленной активности");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        logEvent("onDestroy", "Активность уничтожена, память освобождена");
    }
}
