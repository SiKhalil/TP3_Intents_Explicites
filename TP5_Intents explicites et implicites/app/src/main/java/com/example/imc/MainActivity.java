package com.example.imc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPrenom;
    private EditText etPoids;
    private EditText etTaille;
    private RadioButton rbHomme;
    private RadioButton rbFemme;
    private Button btnCalculer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        init();

        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String prenom = etPrenom.getText().toString().trim();
                String poids = etPoids.getText().toString().trim();
                String taille = etTaille.getText().toString().trim();

                if (prenom.isEmpty()) {
                    etPrenom.setError("Saisissez le prénom");
                    return;
                }
                if (poids.isEmpty()) {
                    etPoids.setError("Saisissez le poids");
                    return;
                }
                if (taille.isEmpty()) {
                    etTaille.setError("Saisissez la taille");
                    return;
                }

                Intent intent = new Intent(MainActivity.this, ResultatActivity.class);
                intent.putExtra("prenom", prenom);
                intent.putExtra("poids", Double.parseDouble(poids));
                intent.putExtra("taille", Double.parseDouble(taille));
                intent.putExtra("homme", rbHomme.isChecked());
                startActivity(intent);
            }
        });
    }

    private void init() {
        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);
        btnCalculer = findViewById(R.id.btnCalculer);
    }
}
