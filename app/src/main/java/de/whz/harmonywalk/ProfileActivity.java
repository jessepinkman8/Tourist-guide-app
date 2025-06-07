package de.whz.harmonywalk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ProfileActivity extends AppCompatActivity {
    ImageView ivBack;
    Button button_save;
    TextInputEditText et_name, et_mail, et_phone, et_password_one, et_password_two;
    TextInputLayout tl_name, tl_mail, tl_phone, tl_password_one, tl_password_two;
    public static SharedPreferences sharedPreferences;
    public static SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String language = LocaleHelper.getLanguage(this);
        LocaleHelper.setLocale(this, language);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sharedPreferences = getSharedPreferences("HarmonyWalk", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
        ivBack = findViewById(R.id.ivBack);
        button_save = findViewById(R.id.button_save);
        et_name = findViewById(R.id.et_name);
        et_mail = findViewById(R.id.et_mail);
        et_phone = findViewById(R.id.et_phone);
        et_password_one = findViewById(R.id.et_password_one);
        et_password_two = findViewById(R.id.et_password_two);
        tl_name = findViewById(R.id.tl_name);
        tl_mail = findViewById(R.id.tl_mail);
        tl_phone = findViewById(R.id.tl_phone);
        tl_password_one = findViewById(R.id.tl_password_one);
        tl_password_two = findViewById(R.id.tl_password_two);

        et_name.setText(sharedPreferences.getString("name",""));
        et_mail.setText(sharedPreferences.getString("email",""));
        et_phone.setText(sharedPreferences.getString("phone",""));
        et_password_one.setText(sharedPreferences.getString("password",""));
        et_password_two.setText(sharedPreferences.getString("password",""));
        ivBack.setOnClickListener(v -> {
            finish();
        });
        button_save.setOnClickListener(v -> {
            if (TextUtils.isEmpty(et_name.getText())) {
               tl_name.setError("Please Enter Name");
            } else if (TextUtils.isEmpty(et_mail.getText())) {
                tl_name.setError(null);
                tl_mail.setError("Please Enter Email Address");
            } else if (TextUtils.isEmpty(et_phone.getText())) {
                tl_mail.setError(null);
                tl_phone.setError("Please Enter Phone Number");
            } else if (TextUtils.isEmpty(et_password_one.getText())) {
                tl_phone.setError(null);
                tl_password_one.setError("Please Enter Password");
            } else if (TextUtils.isEmpty(et_password_two.getText())) {
                tl_password_one.setError(null);
                tl_password_two.setError("Please Enter Password");
            }else if (!et_password_one.getText().toString().equals(et_password_two.getText().toString())) {
                tl_password_two.setError("Please Confirm Password");
            }
            else {
                tl_password_two.setError(null);
                editor.putString("name",et_name.getText().toString());
                editor.putString("email",et_mail.getText().toString());
                editor.putString("phone",et_phone.getText().toString());
                editor.putString("password",et_password_one.getText().toString());
                editor.apply();
                finish();
            }
        });


    }
}