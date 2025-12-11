package com.bis5.fares.ui.utilisateurs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Utilisateur;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;

public class AddUtilisateurFragment extends Fragment {

    private UtilisateurViewModel utilisateurViewModel;
    private TextInputEditText editTextNomComplet;
    private TextInputEditText editTextEmail;
    private TextInputEditText editTextMotDePasse;
    private AutoCompleteTextView spinnerRole;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_utilisateur, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        utilisateurViewModel = new ViewModelProvider(this).get(UtilisateurViewModel.class);

        MaterialToolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getParentFragmentManager().popBackStack());

        editTextNomComplet = view.findViewById(R.id.editTextNomComplet);
        editTextEmail = view.findViewById(R.id.editTextEmail);
        editTextMotDePasse = view.findViewById(R.id.editTextMotDePasse);
        spinnerRole = view.findViewById(R.id.spinnerRole);
        Button buttonSave = view.findViewById(R.id.buttonSave);

        String[] roles = getResources().getStringArray(R.array.roles);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, roles);
        spinnerRole.setAdapter(adapter);

        buttonSave.setOnClickListener(v -> {
            if (saveUtilisateur()) {
                getParentFragmentManager().popBackStack();
            }
        });
    }

    private boolean saveUtilisateur() {
        String nomComplet = editTextNomComplet.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String motDePasse = editTextMotDePasse.getText().toString().trim();
        String role = spinnerRole.getText().toString();

        if (nomComplet.isEmpty() || email.isEmpty() || motDePasse.isEmpty() || role.isEmpty()) {
            Toast.makeText(getContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return false;
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.nomComplet = nomComplet;
        utilisateur.email = email;
        utilisateur.motDePasse = motDePasse; // In a real app, hash this!
        utilisateur.role = role;

        utilisateurViewModel.insert(utilisateur);
        Toast.makeText(getContext(), "Utilisateur créé", Toast.LENGTH_SHORT).show();
        return true;
    }
}
