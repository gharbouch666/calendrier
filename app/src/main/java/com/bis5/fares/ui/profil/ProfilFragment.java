package com.bis5.fares.ui.profil;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Utilisateur;
import com.bis5.fares.ui.login.LoginActivity;
import com.bis5.fares.ui.utilisateurs.UtilisateurViewModel;
import com.google.android.material.textfield.TextInputEditText;

public class ProfilFragment extends Fragment {

    private UtilisateurViewModel utilisateurViewModel;
    private TextView textViewNomComplet;
    private TextView textViewEmail;
    private TextView textViewRole;
    private Utilisateur currentUser;

    // In a real app, you'd get the logged-in user's ID.
    private int currentUserId = 1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        utilisateurViewModel = new ViewModelProvider(this).get(UtilisateurViewModel.class);

        textViewNomComplet = view.findViewById(R.id.textViewNomComplet);
        textViewEmail = view.findViewById(R.id.textViewEmail);
        textViewRole = view.findViewById(R.id.textViewRole);
        Button buttonEditInfo = view.findViewById(R.id.buttonEditInfo);
        Button buttonChangePassword = view.findViewById(R.id.buttonChangePassword);
        Button buttonLogout = view.findViewById(R.id.buttonLogout);

        // This is a placeholder. In a real app, you would observe a LiveData for a single user.
        utilisateurViewModel.getAllUtilisateurs().observe(getViewLifecycleOwner(), utilisateurs -> {
            for (Utilisateur u : utilisateurs) {
                if (u.id == currentUserId) {
                    currentUser = u;
                    updateUI();
                    break;
                }
            }
        });

        buttonEditInfo.setOnClickListener(v -> showEditInfoDialog());
        buttonChangePassword.setOnClickListener(v -> showChangePasswordDialog());
        buttonLogout.setOnClickListener(v -> logout());
    }

    private void updateUI() {
        if (currentUser != null) {
            textViewNomComplet.setText(currentUser.nomComplet);
            textViewEmail.setText(currentUser.email);
            textViewRole.setText(currentUser.role);
        }
    }

    private void showEditInfoDialog() {
        if (currentUser == null) return;

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Modifier les informations");

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_edit_profil, null);
        builder.setView(dialogView);

        final TextInputEditText editNom = dialogView.findViewById(R.id.editTextNomComplet);
        final TextInputEditText editEmail = dialogView.findViewById(R.id.editTextEmail);

        editNom.setText(currentUser.nomComplet);
        editEmail.setText(currentUser.email);

        builder.setPositiveButton("Sauvegarder", (dialog, which) -> {
            currentUser.nomComplet = editNom.getText().toString();
            currentUser.email = editEmail.getText().toString();
            utilisateurViewModel.update(currentUser);
            Toast.makeText(getContext(), "Profil mis à jour", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Annuler", null);
        builder.create().show();
    }

    private void showChangePasswordDialog() {
        if (currentUser == null) return;

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Changer le mot de passe");

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_change_password, null);
        builder.setView(dialogView);

        final TextInputEditText editPassword = dialogView.findViewById(R.id.editTextPassword);

        builder.setPositiveButton("Sauvegarder", (dialog, which) -> {
            String newPassword = editPassword.getText().toString();
            if (!newPassword.isEmpty()) {
                currentUser.motDePasse = newPassword; // Remember to hash this in a real app
                utilisateurViewModel.update(currentUser);
                Toast.makeText(getContext(), "Mot de passe mis à jour", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Le mot de passe ne peut pas être vide", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.create().show();
    }

    private void logout() {
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        getActivity().finish();
    }
}
