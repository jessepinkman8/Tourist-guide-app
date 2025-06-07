package de.whz.harmonywalk;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LanguageActivity extends AppCompatActivity {
    LinearLayout ll_english, ll_german;
    ImageView ivBack, iv_english_check, iv_german_check;
    String currentLanguage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        // Apply saved language
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_language);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupClickListeners();
        updateLanguageSelection();
    }

    private void initViews() {
        ivBack = findViewById(R.id.ivBack);
        ll_english = findViewById(R.id.ll_english);
        ll_german = findViewById(R.id.ll_german);
        iv_english_check = findViewById(R.id.iv_english_check);
        iv_german_check = findViewById(R.id.iv_german_check);

        currentLanguage = LocaleHelper.getLanguage(this);
    }

    private void setupClickListeners() {
        ivBack.setOnClickListener(v -> finish());

        ll_english.setOnClickListener(v -> {
            selectLanguage("en");
        });

        ll_german.setOnClickListener(v -> {
            selectLanguage("de");
        });
    }

    private void selectLanguage(String languageCode) {
        if (!currentLanguage.equals(languageCode)) {
            LocaleHelper.setLocale(this, languageCode);
            currentLanguage = languageCode;

            // Restart the app to apply language changes
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finishAffinity();
        }
    }

    private void updateLanguageSelection() {
        // Reset all check marks
        iv_english_check.setImageResource(android.R.drawable.radiobutton_off_background);
        iv_german_check.setImageResource(android.R.drawable.radiobutton_off_background);

        // Set check mark for current language
        if (currentLanguage.equals("en")) {
            iv_english_check.setImageResource(android.R.drawable.radiobutton_on_background);
        } else if (currentLanguage.equals("de")) {
            iv_german_check.setImageResource(android.R.drawable.radiobutton_on_background);
        }
    }
}