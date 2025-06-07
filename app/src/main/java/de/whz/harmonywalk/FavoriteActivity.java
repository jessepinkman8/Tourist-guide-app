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
    RelativeLayout button_wooden_bridge, button_st_marys_cathedral, button_robert_schumann, button_swan_pond, button_pirate_ship, button_gewand_house, button_forest_park;
    ImageView ivBack;
    RelativeLayout button_zum_goldnen_anker, button_grammar_school, button_former_german_house, button_august_horch_museum, button_osterstein_castle, button_zwickau_town_hall, button_robert_schumann_house;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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


        button_zum_goldnen_anker = findViewById(R.id.button_zum_goldnen_anker);
        button_grammar_school = findViewById(R.id.button_grammar_school);
        button_former_german_house = findViewById(R.id.button_former_german_house);
        button_august_horch_museum = findViewById(R.id.button_august_horch_museum);
        button_osterstein_castle = findViewById(R.id.button_osterstein_castle);
        button_zwickau_town_hall = findViewById(R.id.button_zwickau_town_hall);
        button_robert_schumann_house = findViewById(R.id.button_robert_schumann_house);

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


        button_robert_schumann_house.setOnClickListener(v -> {
            Intent intent = new Intent(this, RobertSchumannHouseActivity.class);
            startActivity(intent);
        });

        button_august_horch_museum.setOnClickListener(v -> {
            Intent intent = new Intent(this, AugustHorchMuseumActivity.class);
            startActivity(intent);
        });
        button_grammar_school.setOnClickListener(v -> {
            Intent intent = new Intent(this, GrammarSchoolActivity.class);
            startActivity(intent);
        });
        button_osterstein_castle.setOnClickListener(v -> {
            Intent intent = new Intent(this, OstersteinCastleActivity.class);
            startActivity(intent);
        });

        button_zum_goldnen_anker.setOnClickListener(v -> {
            Intent intent = new Intent(this, ZumGoldnenAnkerActivity.class);
            startActivity(intent);
        });
        button_zwickau_town_hall.setOnClickListener(v -> {
            Intent intent = new Intent(this, ZwickauTownHallActivity.class);
            startActivity(intent);
        });

        button_former_german_house.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormerGermanHouseActivity.class);
            startActivity(intent);
        });
        button_former_german_house.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormerGermanHouseActivity.class);
            startActivity(intent);
        });


    }

    @Override
    protected void onResume() {
        super.onResume();

        if (sharedPreferences.getBoolean("fav_wood_bridge", false)) {
            button_wooden_bridge.setVisibility(View.VISIBLE);
        } else {
            button_wooden_bridge.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_forest_park", false)) {
            button_forest_park.setVisibility(View.VISIBLE);
        } else {
            button_forest_park.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_gewand_house", false)) {
            button_gewand_house.setVisibility(View.VISIBLE);
        } else {
            button_gewand_house.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_pirate_ship", false)) {
            button_pirate_ship.setVisibility(View.VISIBLE);
        } else {
            button_pirate_ship.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_robert_schumann", false)) {
            button_robert_schumann.setVisibility(View.VISIBLE);
        } else {
            button_robert_schumann.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_st_mary", false)) {
            button_st_marys_cathedral.setVisibility(View.VISIBLE);
        } else {
            button_st_marys_cathedral.setVisibility(View.GONE);
        }

        if (sharedPreferences.getBoolean("fav_swan_pond", false)) {
            button_swan_pond.setVisibility(View.VISIBLE);
        } else {
            button_swan_pond.setVisibility(View.GONE);
        }

        //For checking whether its makes fav
        if (sharedPreferences.getBoolean("fav_robert_schumann_house", false)) {
            button_robert_schumann_house.setVisibility(View.VISIBLE);
        } else {
            button_robert_schumann_house.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_zwickau_town_hall", false)) {
            button_zwickau_town_hall.setVisibility(View.VISIBLE);
        } else {
            button_zwickau_town_hall.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_osterstein_castle", false)) {
            button_osterstein_castle.setVisibility(View.VISIBLE);
        } else {
            button_osterstein_castle.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_august_horch_museum", false)) {
            button_august_horch_museum.setVisibility(View.VISIBLE);
        } else {
            button_august_horch_museum.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_former_german_house", false)) {
            button_former_german_house.setVisibility(View.VISIBLE);
        } else {
            button_former_german_house.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_grammar_school", false)) {
            button_grammar_school.setVisibility(View.VISIBLE);
        } else {
            button_grammar_school.setVisibility(View.GONE);
        }
        if (sharedPreferences.getBoolean("fav_zum_goldnen_anker", false)) {
            button_zum_goldnen_anker.setVisibility(View.VISIBLE);
        } else {
            button_zum_goldnen_anker.setVisibility(View.GONE);
        }


    }
}