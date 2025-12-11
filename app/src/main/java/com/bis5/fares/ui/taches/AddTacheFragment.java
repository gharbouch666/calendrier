package com.bis5.fares.ui.taches;

import android.app.DatePickerDialog;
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
import com.bis5.fares.data.model.Groupe;
import com.bis5.fares.data.model.Tache;
import com.bis5.fares.data.model.Utilisateur;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AddTacheFragment extends Fragment {

    private TacheViewModel tacheViewModel;
    private TextInputEditText editTextTitre;
    private TextInputEditText editTextDescription;
    private TextInputEditText editTextDateEcheance;
    private AutoCompleteTextView spinnerStatut;
    private AutoCompleteTextView spinnerUtilisateur;
    private AutoCompleteTextView spinnerGroupe;
    private long dateEcheance = System.currentTimeMillis();
    private List<Utilisateur> utilisateurList = new ArrayList<>();
    private List<Groupe> groupeList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_tache, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tacheViewModel = new ViewModelProvider(this).get(TacheViewModel.class);

        MaterialToolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getParentFragmentManager().popBackStack());

        editTextTitre = view.findViewById(R.id.editTextTitre);
        editTextDescription = view.findViewById(R.id.editTextDescription);
        editTextDateEcheance = view.findViewById(R.id.editTextDateEcheance);
        spinnerStatut = view.findViewById(R.id.spinnerStatut);
        spinnerUtilisateur = view.findViewById(R.id.spinnerUtilisateur);
        spinnerGroupe = view.findViewById(R.id.spinnerGroupe);
        Button buttonSave = view.findViewById(R.id.buttonSaveTache);

        setupSpinners();

        editTextDateEcheance.setOnClickListener(v -> showDatePicker());
        updateDateEcheanceText();

        buttonSave.setOnClickListener(v -> {
            if (saveTache()) {
                getParentFragmentManager().popBackStack();
            }
        });
    }

    private void setupSpinners() {
        // Statut
        String[] statuts = getResources().getStringArray(R.array.statuts);
        ArrayAdapter<String> statutAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, statuts);
        spinnerStatut.setAdapter(statutAdapter);

        // Utilisateur
        final ArrayAdapter<String> utilisateurAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, new ArrayList<>());
        spinnerUtilisateur.setAdapter(utilisateurAdapter);
        tacheViewModel.getAllUtilisateurs().observe(getViewLifecycleOwner(), utilisateurs -> {
            this.utilisateurList = utilisateurs;
            List<String> userNames = new ArrayList<>();
            for (Utilisateur user : utilisateurs) {
                userNames.add(user.nomComplet);
            }
            utilisateurAdapter.clear();
            utilisateurAdapter.addAll(userNames);
            utilisateurAdapter.notifyDataSetChanged();
        });

        // Groupe
        final ArrayAdapter<String> groupeAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, new ArrayList<>());
        spinnerGroupe.setAdapter(groupeAdapter);
        tacheViewModel.getAllGroupes().observe(getViewLifecycleOwner(), groupes -> {
            this.groupeList = groupes;
            List<String> groupNames = new ArrayList<>();
            for (Groupe groupe : groupes) {
                groupNames.add(groupe.nom);
            }
            groupeAdapter.clear();
            groupeAdapter.addAll(groupNames);
            groupeAdapter.notifyDataSetChanged();
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        new DatePickerDialog(getContext(), (view, year1, monthOfYear, dayOfMonth) -> {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year1, monthOfYear, dayOfMonth);
            dateEcheance = calendar.getTimeInMillis();
            updateDateEcheanceText();
        }, year, month, day).show();
    }

    private void updateDateEcheanceText() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE);
        editTextDateEcheance.setText(sdf.format(dateEcheance));
    }

    private boolean saveTache() {
        String titre = editTextTitre.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String statut = spinnerStatut.getText().toString();
        String utilisateurNom = spinnerUtilisateur.getText().toString();
        String groupeNom = spinnerGroupe.getText().toString();

        if (titre.isEmpty() || statut.isEmpty()) {
            Toast.makeText(getContext(), "Le titre et le statut sont requis", Toast.LENGTH_SHORT).show();
            return false;
        }

        Tache tache = new Tache();
        tache.titre = titre;
        tache.description = description;
        tache.dateEcheance = dateEcheance;
        tache.statut = statut;

        // Find selected user ID
        for (Utilisateur user : utilisateurList) {
            if (user.nomComplet.equals(utilisateurNom)) {
                tache.utilisateurId = user.id;
                break;
            }
        }

        // Find selected group ID
        for (Groupe groupe : groupeList) {
            if (groupe.nom.equals(groupeNom)) {
                tache.groupeId = groupe.id;
                break;
            }
        }

        tacheViewModel.insert(tache);
        Toast.makeText(getContext(), "Tâche créée", Toast.LENGTH_SHORT).show();
        return true;
    }
}
