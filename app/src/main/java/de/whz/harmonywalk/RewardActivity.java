package de.whz.harmonywalk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.progressindicator.LinearProgressIndicator;

public class RewardActivity extends AppCompatActivity {
    public static SharedPreferences sharedPreferences;
    public static SharedPreferences.Editor editor;
    TextView tv_point, placeVisited, tv_percent, tvVisited;
    ImageView ivBack;
    LinearProgressIndicator progressIndicator;
    Integer visited=0,total=7;
    Double percentage=0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reward);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sharedPreferences = getSharedPreferences("HarmonyWalk", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();

        tv_point = findViewById(R.id.tv_point);
        ivBack = findViewById(R.id.ivBack);
        placeVisited = findViewById(R.id.placeVisited);
        tv_percent = findViewById(R.id.tv_percent);
        tvVisited = findViewById(R.id.tvVisited);
        progressIndicator = findViewById(R.id.progressIndicator);

        ivBack.setOnClickListener(v -> {
            finish();
        });
        tvVisited.setOnClickListener(v -> {
            Intent intent = new Intent(this, VisitActivity.class);
            startActivity(intent);
        });
    }

    @SuppressLint("SetTextI18n")
    @Override
    protected void onResume() {
        super.onResume();
        visited=0;
        if (sharedPreferences.getBoolean("switchBridgeStatus", false)) {
            visited++;
        }
        if (sharedPreferences.getBoolean("switchRobertStatus", false)) {
            visited++;
        }
        if (sharedPreferences.getBoolean("switchPirateStatus", false)){
            visited++;
        }
        if (sharedPreferences.getBoolean("switchSwanStatus", false)) {
            visited++;
        }
        if (sharedPreferences.getBoolean("switchForestStatus", false)){
            visited++;
        }
        if (sharedPreferences.getBoolean("switchGewandStatus", false)){
            visited++;
        }
        if (sharedPreferences.getBoolean("switchCathedralStatus", false))
        {
            visited++;
        }

        if (visited>0){
            tv_point.setText(String.valueOf(visited*10));
            placeVisited.setText(visited+"/"+total);
            percentage= (visited.doubleValue() /total.doubleValue()) *100;
            tv_percent.setText(String.format("%.2f",percentage)+"%");
            progressIndicator.setProgress(percentage.intValue());

        }else {
            tv_point.setText("0");
            placeVisited.setText("0");
            tv_percent.setText("0");
            progressIndicator.setProgress(0);

        }
    }
}