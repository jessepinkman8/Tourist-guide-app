package de.whz.harmonywalk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

public class VisitActivity extends AppCompatActivity {
    MaterialSwitch switchBridge, switchCathedral, switchSwan, switchRobert, switchPirate, switchGewand, switchForest;
    RelativeLayout button_wooden_bridge, button_st_marys_cathedral, button_robert_schumann, button_swan_pond, button_pirate_ship, button_gewand_house, button_forest_park;
    ImageView ivBack;
    public static SharedPreferences sharedPreferences;
    public static SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_visit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sharedPreferences = getSharedPreferences("HarmonyWalk", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();

        ivBack = findViewById(R.id.ivBack);
        button_wooden_bridge = findViewById(R.id.button_wooden_bridge);
        button_st_marys_cathedral = findViewById(R.id.button_st_marys_cathedral);
        button_robert_schumann = findViewById(R.id.button_robert_schumann);
        button_swan_pond = findViewById(R.id.button_swan_pond);
        button_pirate_ship = findViewById(R.id.button_pirate_ship);
        button_gewand_house = findViewById(R.id.button_gewand_house);
        button_forest_park = findViewById(R.id.button_forest_park);
        switchRobert = findViewById(R.id.switchRobert);
        switchBridge = findViewById(R.id.switchBridge);
        switchCathedral = findViewById(R.id.switchCathedral);
        switchForest = findViewById(R.id.switchForest);
        switchSwan = findViewById(R.id.switchSwan);
        switchPirate = findViewById(R.id.switchPirate);
        switchGewand = findViewById(R.id.switchGewand);


        ivBack.setOnClickListener(v -> {
            finish();
        });
        button_wooden_bridge.setOnClickListener(v -> {
            Intent intent = new Intent(this, WoodBridgeActivity.class);
            startActivity(intent);
        });
        button_st_marys_cathedral.setOnClickListener(v -> {
            Intent intent = new Intent(this, StMarysCathedralAcivity.class);
            startActivity(intent);
        });
        button_robert_schumann.setOnClickListener(v -> {
            Intent intent = new Intent(this, RobertSchumannActivity.class);
            startActivity(intent);
        });
        button_swan_pond.setOnClickListener(v -> {
            Intent intent = new Intent(this, SwanPondActivity.class);
            startActivity(intent);
        });
        button_pirate_ship.setOnClickListener(v -> {
            Intent intent = new Intent(this, PirateShipActivity.class);
            startActivity(intent);
        });
        button_gewand_house.setOnClickListener(v -> {
            Intent intent = new Intent(this, GewandHouseActivity.class);
            startActivity(intent);
        });
        button_forest_park.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForestParkActivity.class);
            startActivity(intent);
        });


        switchBridge.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchBridgeStatus", isChecked);
            editor.apply();

        });
        switchCathedral.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchCathedralStatus", isChecked);
            editor.apply();

        });
        switchForest.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchForestStatus", isChecked);
            editor.apply();

        });
        switchGewand.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchGewandStatus", isChecked);
            editor.apply();

        });
        switchSwan.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchSwanStatus", isChecked);
            editor.apply();

        });
        switchPirate.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchPirateStatus", isChecked);
            editor.apply();

        });
        switchRobert.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            editor.putBoolean("switchRobertStatus", isChecked);
            editor.apply();

        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        switchBridge.setChecked(sharedPreferences.getBoolean("switchBridgeStatus", false));
        switchRobert.setChecked(sharedPreferences.getBoolean("switchRobertStatus", false));
        switchPirate.setChecked(sharedPreferences.getBoolean("switchPirateStatus", false));
        switchSwan.setChecked(sharedPreferences.getBoolean("switchSwanStatus", false));
        switchForest.setChecked(sharedPreferences.getBoolean("switchForestStatus", false));
        switchGewand.setChecked(sharedPreferences.getBoolean("switchGewandStatus", false));
        switchCathedral.setChecked(sharedPreferences.getBoolean("switchCathedralStatus", false));

    }
}