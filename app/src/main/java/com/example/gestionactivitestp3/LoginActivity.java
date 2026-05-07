package com.example.gestionactivitestp3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.gestionactivitestp3.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Data Binding
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // CORRECTION : getText() avec toString()
                String login = binding.editTextLogin.getText().toString();

                NewsListApplication app = (NewsListApplication) getApplicationContext();
                app.setLogin(login);

                Intent intent = new Intent(LoginActivity.this, NewsActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}