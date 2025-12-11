package com.bis5.fares.ui.utilisateurs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.bis5.fares.data.model.Utilisateur;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class UtilisateurListFragment extends Fragment {

    private UtilisateurViewModel utilisateurViewModel;
    private View emptyStateLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_utilisateur_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerview);
        emptyStateLayout = view.findViewById(R.id.emptyStateLayout);
        final UtilisateurListAdapter adapter = new UtilisateurListAdapter();
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        setupEmptyState();

        utilisateurViewModel = new ViewModelProvider(this).get(UtilisateurViewModel.class);
        utilisateurViewModel.getAllUtilisateurs().observe(getViewLifecycleOwner(), utilisateurs -> {
            adapter.submitList(utilisateurs);
            if (utilisateurs == null || utilisateurs.isEmpty()) {
                emptyStateLayout.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyStateLayout.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fab);
        fab.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_view, new AddUtilisateurFragment())
                    .addToBackStack(null)
                    .commit();
        });

        adapter.setOnItemClickListener(utilisateur -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_view, EditUtilisateurFragment.newInstance(utilisateur))
                    .addToBackStack(null)
                    .commit();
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
                Utilisateur utilisateur = adapter.getCurrentList().get(position);

                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer l\'utilisateur")
                        .setMessage("Êtes-vous sûr de vouloir supprimer cet utilisateur ?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            utilisateurViewModel.delete(utilisateur);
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

        emptyStateIcon.setImageResource(android.R.drawable.ic_menu_myplaces); // A standard, safe icon
        emptyStateText.setText("Aucun utilisateur trouvé. Appuyez sur '+' pour en ajouter un.");
    }
}
