package com.example.minhasmetasdodia;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    CheckBox meta1, meta2, meta3;
    EditText descricao1, descricao2, descricao3;
    ProgressBar progresso;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("MinhasMetas", MODE_PRIVATE);

        meta1 = findViewById(R.id.meta1);
        meta2 = findViewById(R.id.meta2);
        meta3 = findViewById(R.id.meta3);

        descricao1 = findViewById(R.id.descricao1);
        descricao2 = findViewById(R.id.descricao2);
        descricao3 = findViewById(R.id.descricao3);

        progresso = findViewById(R.id.progresso);
        Button resetButton = findViewById(R.id.resetButton);

        // Restaurar estado salvo
        meta1.setChecked(prefs.getBoolean("meta1_checked", false));
        meta2.setChecked(prefs.getBoolean("meta2_checked", false));
        meta3.setChecked(prefs.getBoolean("meta3_checked", false));

        descricao1.setText(prefs.getString("descricao1", ""));
        descricao2.setText(prefs.getString("descricao2", ""));
        descricao3.setText(prefs.getString("descricao3", ""));

        atualizarProgresso();

        // Listeners para salvar automaticamente
        meta1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("meta1_checked", isChecked).apply();
            atualizarProgresso();
        });

        meta2.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("meta2_checked", isChecked).apply();
            atualizarProgresso();
        });

        meta3.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("meta3_checked", isChecked).apply();
            atualizarProgresso();
        });

        descricao1.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) prefs.edit().putString("descricao1", descricao1.getText().toString()).apply();
        });

        descricao2.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) prefs.edit().putString("descricao2", descricao2.getText().toString()).apply();
        });

        descricao3.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) prefs.edit().putString("descricao3", descricao3.getText().toString()).apply();
        });

        // Botão de reset
        resetButton.setOnClickListener(v -> {
            meta1.setChecked(false);
            meta2.setChecked(false);
            meta3.setChecked(false);

            descricao1.setText("");
            descricao2.setText("");
            descricao3.setText("");

            prefs.edit().clear().apply();
            atualizarProgresso();
        });
    }

    private void atualizarProgresso() {
        int progressoAtual = 0;
        if (meta1.isChecked()) progressoAtual++;
        if (meta2.isChecked()) progressoAtual++;
        if (meta3.isChecked()) progressoAtual++;
        progresso.setProgress(progressoAtual);
    }
}
