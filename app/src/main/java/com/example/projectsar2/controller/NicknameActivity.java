package com.example.projectsar2.controller;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class NicknameActivity extends AppCompatActivity {

    public static final String PREF_PROFILE = "profile";
    public static final String KEY_NAME = "name";

    private TextInputEditText etNick;
    private MaterialButton btnContinue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ Егер ник бұрыннан бар болса → MainActivity
        String savedNick = getSharedPreferences(PREF_PROFILE, Context.MODE_PRIVATE)
                .getString(KEY_NAME, null);

        if (savedNick != null && !savedNick.trim().isEmpty()) {
            Intent i = new Intent(this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            finish();
            return;
        }

        setContentView(R.layout.activity_nickname);

        etNick = findViewById(R.id.etNick);
        btnContinue = findViewById(R.id.btnContinue);

        btnContinue.setOnClickListener(v -> {
            String nick = etNick.getText() == null ? "" : etNick.getText().toString().trim();

            if (nick.isEmpty()) {
                Toast.makeText(this, "Никнейм енгіз!", Toast.LENGTH_SHORT).show();
                return;
            }

            getSharedPreferences(PREF_PROFILE, Context.MODE_PRIVATE)
                    .edit()
                    .putString(KEY_NAME, nick)
                    .apply();

            Intent i = new Intent(this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });
    }
}