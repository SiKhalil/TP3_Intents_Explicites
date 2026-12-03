package com.example.imc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;

public class ResultatActivity extends AppCompatActivity {

    private TextView textIMC;
    private TextView textETAT;
    private Button btnBack;
    private Button btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);
        init();

        Intent intent = getIntent();
        String prenom = intent.getStringExtra("prenom");
        double poids = intent.getDoubleExtra("poids", 0);
        double taille = intent.getDoubleExtra("taille", 0);
        boolean homme = intent.getBooleanExtra("homme", true);

        if (taille <= 0) {
            textIMC.setText("Taille invalide");
        } else {
            double imc = poids / (taille * taille);
            String civilite = homme ? "Monsieur " : "Madame ";
            textIMC.setText(civilite + prenom + " votre IMC est : " + String.format(Locale.US, "%.2f", imc));

            if (imc < 18.5) {
                textETAT.setText("maigreur");
                textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorOrange));
            } else if (imc <= 25) {
                textETAT.setText("normal");
                textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorGreen));
            } else if (imc <= 30) {
                textETAT.setText("surpoids");
                textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorOrange));
            } else {
                textETAT.setText("obésité");
                textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorRed));
            }
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent appel = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:123"));
                startActivity(appel);
            }
        });
    }

    private void init() {
        textIMC = findViewById(R.id.textIMC);
        textETAT = findViewById(R.id.textETAT);
        btnBack = findViewById(R.id.btnBack);
        btnCall = findViewById(R.id.btnCall);
    }
}
