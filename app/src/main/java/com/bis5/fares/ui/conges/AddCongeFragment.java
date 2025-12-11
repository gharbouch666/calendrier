package com.bis5.fares.ui.conges;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Conge;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddCongeFragment extends Fragment {

    private CongeViewModel congeViewModel;
    private TextInputEditText editTextDateDebut;
    private TextInputEditText editTextDateFin;
    private TextInputEditText editTextMotif;
    private long dateDebut = System.currentTimeMillis();
    private long dateFin = System.currentTimeMillis();
    // In a real app, you would get the logged-in user's ID.
    private int currentUserId = 1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_conge, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        congeViewModel = new ViewModelProvider(this).get(CongeViewModel.class);

        MaterialToolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getParentFragmentManager().popBackStack());

        editTextDateDebut = view.findViewById(R.id.editTextDateDebut);
        editTextDateFin = view.findViewById(R.id.editTextDateFin);
        editTextMotif = view.findViewById(R.id.editTextMotif);
        Button buttonSave = view.findViewById(R.id.buttonSaveConge);

        editTextDateDebut.setOnClickListener(v -> showDatePicker(true));
        editTextDateFin.setOnClickListener(v -> showDatePicker(false));
        updateDateTexts();

        buttonSave.setOnClickListener(v -> {
            saveConge();
            getParentFragmentManager().popBackStack();
        });
    }

    private void showDatePicker(final boolean isStartDate) {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        new DatePickerDialog(getContext(), (view, year1, monthOfYear, dayOfMonth) -> {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year1, monthOfYear, dayOfMonth);
            if (isStartDate) {
                dateDebut = calendar.getTimeInMillis();
            } else {
                dateFin = calendar.getTimeInMillis();
            }
            updateDateTexts();
        }, year, month, day).show();
    }

    private void updateDateTexts() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE);
        editTextDateDebut.setText(sdf.format(dateDebut));
        editTextDateFin.setText(sdf.format(dateFin));
    }

    private void saveConge() {
        String motif = editTextMotif.getText().toString().trim();

        Conge conge = new Conge();
        conge.utilisateurId = currentUserId;
        conge.dateDebut = dateDebut;
        conge.dateFin = dateFin;
        conge.motif = motif;
        conge.statut = "En attente"; // Default status

        congeViewModel.insert(conge);
        Toast.makeText(getContext(), "Demande de congé envoyée", Toast.LENGTH_SHORT).show();
    }
}
