package de.whz.harmonywalk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GewandHouseActivity extends AppCompatActivity {
    public static SharedPreferences sharedPreferences;
    public static SharedPreferences.Editor editor;
    ImageView iv_fav,iv_map,ivBack;
    Boolean fav;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gewand_house);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sharedPreferences = getSharedPreferences("HarmonyWalk", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
        iv_fav = findViewById(R.id.iv_fav);
        iv_map = findViewById(R.id.iv_map);
        ivBack = findViewById(R.id.ivBack);
        ivBack.setOnClickListener(v -> {
            finish();
        });

        fav=sharedPreferences.getBoolean("fav_gewand_house",false);
        if (fav){
            iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_red));
        }else {
            iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_black));
        }

        iv_fav.setOnClickListener(v -> {
            if (fav){
                iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_black));
                fav=false;
                editor.putBoolean("fav_gewand_house",false);
                editor.apply();
            }else {
                iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_red));
                editor.putBoolean("fav_gewand_house",true);
                fav=true;
                editor.apply();

            }
        });
        iv_map.setOnClickListener(v -> {
            double latitude = 50.7174108;
            double longitude = 12.4981103;

            launchMap(latitude, longitude);
        });
    }

    private void launchMap(Double latitude, Double longitude) {

        String uri = "https://www.google.com/maps/dir/?api=1"
                + "&destination=" + latitude + "," + longitude
                + "&travelmode=driving";

        Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Toast.makeText(this, "Google Maps not installed", Toast.LENGTH_SHORT).show();
        }


    }
}