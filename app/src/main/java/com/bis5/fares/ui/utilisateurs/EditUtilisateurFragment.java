package com.bis5.fares.ui.utilisateurs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Utilisateur;

public class EditUtilisateurFragment extends Fragment {

    private static final String ARG_UTILISATEUR = "utilisateur";

    private UtilisateurViewModel utilisateurViewModel;
    private EditText editTextNomComplet;
    private EditText editTextEmail;
    private EditText editTextMotDePasse;
    private Spinner spinnerRole;
    private Utilisateur utilisateur;

    public static EditUtilisateurFragment newInstance(Utilisateur utilisateur) {
        EditUtilisateurFragment fragment = new EditUtilisateurFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_UTILISATEUR, utilisateur);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            utilisateur = (Utilisateur) getArguments().getSerializable(ARG_UTILISATEUR);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_utilisateur, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        utilisateurViewModel = new ViewModelProvider(this).get(UtilisateurViewModel.class);

        editTextNomComplet = view.findViewById(R.id.editTextNomComplet);
        editTextEmail = view.findViewById(R.id.editTextEmail);
        editTextMotDePasse = view.findViewById(R.id.editTextMotDePasse);
        spinnerRole = view.findViewById(R.id.spinnerRole);
        Button buttonSave = view.findViewById(R.id.buttonSave);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getContext(),
                R.array.roles, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRole.setAdapter(adapter);

        if (utilisateur != null) {
            editTextNomComplet.setText(utilisateur.nomComplet);
            editTextEmail.setText(utilisateur.email);
            editTextMotDePasse.setText(utilisateur.motDePasse);
            int spinnerPosition = adapter.getPosition(utilisateur.role);
            spinnerRole.setSelection(spinnerPosition);
        }

        buttonSave.setOnClickListener(v -> {
            updateUtilisateur();
            getParentFragmentManager().popBackStack();
        });
    }

    private void updateUtilisateur() {
        String nomComplet = editTextNomComplet.getText().toString();
        String email = editTextEmail.getText().toString();
        String motDePasse = editTextMotDePasse.getText().toString();
        String role = spinnerRole.getSelectedItem().toString();

        if (utilisateur != null) {
            utilisateur.nomComplet = nomComplet;
            utilisateur.email = email;
            utilisateur.motDePasse = motDePasse;
            utilisateur.role = role;
            utilisateurViewModel.update(utilisateur);
        }
    }
}
