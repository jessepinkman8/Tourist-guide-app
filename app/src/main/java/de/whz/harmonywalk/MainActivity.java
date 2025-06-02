package de.whz.harmonywalk;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    LinearLayout button_bestPlace,button_settings,button_map,button_bestRewards,button_favorites;
    public static SharedPreferences sharedPreferences;
    public static SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        button_bestPlace = findViewById(R.id.button_bestPlace);
        button_settings = findViewById(R.id.button_settings);
        button_map = findViewById(R.id.button_map);
        button_bestRewards = findViewById(R.id.button_bestRewards);
        button_favorites = findViewById(R.id.button_favorites);

        button_bestPlace.setOnClickListener(v ->{
            Intent intent = new Intent(this, de.whz.harmonywalk.BestPlaceActivity.class);
            startActivity(intent);
        } );

        button_favorites.setOnClickListener(v ->{
            Intent intent = new Intent(this, FavoriteActivity.class);
            startActivity(intent);
        } );
        button_settings.setOnClickListener(v ->{
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
        } );
        button_map.setOnClickListener(v ->{
            Intent intent = new Intent(this, MapActivity.class);
            startActivity(intent);
        } );
        button_bestRewards.setOnClickListener(v ->{
            Intent intent = new Intent(this, RewardActivity.class);
            startActivity(intent);
        } );

    }
}