package com.bis5.fares.ui.login;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Utilisateur;
import com.bis5.fares.ui.utilisateurs.UtilisateurViewModel;
import com.google.android.material.textfield.TextInputEditText;

public class SignUpActivity extends AppCompatActivity {

    private UtilisateurViewModel utilisateurViewModel;
    private TextInputEditText editTextNomComplet;
    private TextInputEditText editTextEmail;
    private TextInputEditText editTextPassword;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        utilisateurViewModel = new ViewModelProvider(this).get(UtilisateurViewModel.class);

        editTextNomComplet = findViewById(R.id.editTextNomComplet);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        Button buttonSignUp = findViewById(R.id.buttonSignUp);

        buttonSignUp.setOnClickListener(v -> {
            signUpUser();
        });
    }

    private void signUpUser() {
        String nomComplet = editTextNomComplet.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (nomComplet.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // The first user created is automatically an Admin/RH
        // A more robust system would check if any users exist.
        Utilisateur newUser = new Utilisateur();
        newUser.nomComplet = nomComplet;
        newUser.email = email;
        newUser.motDePasse = password; // In a real app, this MUST be hashed.
        newUser.role = "RH";

        utilisateurViewModel.insert(newUser);
        Toast.makeText(this, "Administrator account created! Please log in.", Toast.LENGTH_LONG).show();
        finish(); // Go back to the login screen
    }
}
