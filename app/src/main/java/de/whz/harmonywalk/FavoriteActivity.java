package de.whz.harmonywalk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FavoriteActivity extends AppCompatActivity {
    public static SharedPreferences sharedPreferences;
    public static SharedPreferences.Editor editor;
    RelativeLayout button_wooden_bridge,button_st_marys_cathedral,button_robert_schumann,button_swan_pond,button_pirate_ship,button_gewand_house,button_forest_park;
    ImageView ivBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favorite);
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

        if (sharedPreferences.getBoolean("fav_wood_bridge",false)){
            button_wooden_bridge.setVisibility(View.VISIBLE);
        }
       if (sharedPreferences.getBoolean("fav_forest_park",false)){
           button_forest_park.setVisibility(View.VISIBLE);
        }
       if (sharedPreferences.getBoolean("fav_gewand_house",false)){
           button_gewand_house.setVisibility(View.VISIBLE);
        }
       if (sharedPreferences.getBoolean("fav_pirate_ship",false)){
           button_pirate_ship.setVisibility(View.VISIBLE);
        }
       if (sharedPreferences.getBoolean("fav_robert_schumann",false)){
           button_robert_schumann.setVisibility(View.VISIBLE);
        }
       if (sharedPreferences.getBoolean("fav_st_mary",false)){
           button_st_marys_cathedral.setVisibility(View.VISIBLE);
        }
       if (sharedPreferences.getBoolean("fav_swan_pond",false)){
           button_swan_pond.setVisibility(View.VISIBLE);
        }

        ivBack.setOnClickListener(v ->{
            finish();
        } );
        button_wooden_bridge.setOnClickListener(v ->{
            Intent intent = new Intent(this, WoodBridgeActivity.class);
            startActivity(intent);
        } );
        button_st_marys_cathedral.setOnClickListener(v ->{
            Intent intent = new Intent(this, StMarysCathedralAcivity.class);
            startActivity(intent);
        } );
        button_robert_schumann.setOnClickListener(v ->{
            Intent intent = new Intent(this, RobertSchumannActivity.class);
            startActivity(intent);
        } );
        button_swan_pond.setOnClickListener(v ->{
            Intent intent = new Intent(this, SwanPondActivity.class);
            startActivity(intent);
        } );
        button_pirate_ship.setOnClickListener(v ->{
            Intent intent = new Intent(this, PirateShipActivity.class);
            startActivity(intent);
        } );
        button_gewand_house.setOnClickListener(v ->{
            Intent intent = new Intent(this, GewandHouseActivity.class);
            startActivity(intent);
        } );
        button_forest_park.setOnClickListener(v ->{
            Intent intent = new Intent(this, ForestParkActivity.class);
            startActivity(intent);
        } );


    }
}