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

public class SwanPondActivity extends AppCompatActivity {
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
        setContentView(R.layout.activity_swan_pond);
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

        fav=sharedPreferences.getBoolean("fav_swan_pond",false);
        if (fav){
            iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_red));
        }else {
            iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_black));
        }

        iv_fav.setOnClickListener(v -> {
            if (fav){
                iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_black));
                fav=false;
                editor.putBoolean("fav_swan_pond",false);
                editor.apply();
            }else {
                iv_fav.setImageDrawable(getDrawable(R.drawable.ic_fav_red));
                editor.putBoolean("fav_swan_pond",true);
                fav=true;
                editor.apply();

            }
        });
        iv_map.setOnClickListener(v -> {
            //Swan pond (50.7134450, 12.4904998)
            double latitude = 50.7134450;
            double longitude = 12.4904998;

            launchMap(latitude, longitude);
        });
    }

    private void launchMap(Double latitude, Double longitude) {

        Uri gmmIntentUri = Uri.parse("geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(Label+Name)");

        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);

        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Toast.makeText(this, "Google Maps not installed", Toast.LENGTH_SHORT).show();
        }

    }
}