package com.bis5.fares.ui.groupes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Groupe;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class GroupeListFragment extends Fragment {

    private GroupeViewModel groupeViewModel;
    private View emptyStateLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_groupe_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerview_groupes);
        emptyStateLayout = view.findViewById(R.id.emptyStateLayout);
        final GroupeListAdapter adapter = new GroupeListAdapter();
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        setupEmptyState();

        groupeViewModel = new ViewModelProvider(this).get(GroupeViewModel.class);
        groupeViewModel.getAllGroupes().observe(getViewLifecycleOwner(), groupes -> {
            adapter.submitList(groupes);
            if (groupes == null || groupes.isEmpty()) {
                emptyStateLayout.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyStateLayout.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fab_add_groupe);
        fab.setOnClickListener(v -> {
            showAddEditGroupeDialog(null);
        });

        adapter.setOnItemClickListener(groupe -> {
            showAddEditGroupeDialog(groupe);
        });

        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0,
                ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Groupe groupe = adapter.getCurrentList().get(position);

                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer le groupe")
                        .setMessage("Êtes-vous sûr de vouloir supprimer ce groupe ?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            groupeViewModel.delete(groupe);
                        })
                        .setNegativeButton("Non", (dialog, which) -> {
                            adapter.notifyItemChanged(position); // Revert the swipe
                        })
                        .show();
            }
        }).attachToRecyclerView(recyclerView);
    }

    private void setupEmptyState() {
        ImageView emptyStateIcon = emptyStateLayout.findViewById(R.id.emptyStateIcon);
        TextView emptyStateText = emptyStateLayout.findViewById(R.id.emptyStateText);

        emptyStateIcon.setImageResource(android.R.drawable.ic_menu_share);
        emptyStateText.setText("Aucun groupe trouvé. Appuyez sur '+' pour en ajouter un.");
    }

    private void showAddEditGroupeDialog(final Groupe groupe) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(groupe == null ? "Ajouter un groupe" : "Modifier le groupe");

        final View customLayout = getLayoutInflater().inflate(R.layout.dialog_add_edit_groupe, null);
        builder.setView(customLayout);

        final TextInputEditText editText = customLayout.findViewById(R.id.editTextGroupeNom);
        if (groupe != null) {
            editText.setText(groupe.nom);
        }

        builder.setPositiveButton("Sauvegarder", (dialog, which) -> {
            String nom = editText.getText().toString();
            if (groupe == null) {
                Groupe newGroupe = new Groupe();
                newGroupe.nom = nom;
                groupeViewModel.insert(newGroupe);
            } else {
                groupe.nom = nom;
                groupeViewModel.update(groupe);
            }
        });
        builder.setNegativeButton("Annuler", null);

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
