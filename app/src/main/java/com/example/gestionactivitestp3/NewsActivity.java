package com.example.gestionactivitestp3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NewsActivity extends AppCompatActivity {

    private String loginUtilisateur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news);

        Button detailsButton = findViewById(R.id.detailsButton);
        Button logoutButton = findViewById(R.id.logoutButton);
        final TextView textViewWelcome = findViewById(R.id.textViewWelcome);

        // Récupérer le login depuis le contexte d'application
        NewsListApplication app = (NewsListApplication) getApplicationContext();
        loginUtilisateur = app.getLogin();

        if (loginUtilisateur != null && !loginUtilisateur.isEmpty()) {
            textViewWelcome.setText("Bienvenue, " + loginUtilisateur + " !");
        } else {
            textViewWelcome.setText("Bienvenue !");
        }

        detailsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NewsActivity.this, DetailsActivity.class);
                startActivity(intent);
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retourner à LoginActivity
                Intent intent = new Intent(NewsActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}