package com.example.gestionactivitestp3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        Button okButton = findViewById(R.id.okButton);
        TextView textViewUserDetails = findViewById(R.id.textViewUserDetails);

        // Récupérer le login depuis le contexte d'application
        NewsListApplication app = (NewsListApplication) getApplicationContext();
        String login = app.getLogin();

        if (login != null && !login.isEmpty()) {
            textViewUserDetails.setText("Détails pour l'utilisateur : " + login);
        } else {
            textViewUserDetails.setText("Détails");
        }

        okButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Retour à NewsActivity
            }
        });
    }
}