package com.bis5.fares.ui.conges;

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
import com.bis5.fares.data.model.Conge;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class CongeListFragment extends Fragment {

    private CongeViewModel congeViewModel;
    private View emptyStateLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_conge_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerview_conges);
        emptyStateLayout = view.findViewById(R.id.emptyStateLayout);
        final CongeListAdapter adapter = new CongeListAdapter();
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        setupEmptyState();

        congeViewModel = new ViewModelProvider(this).get(CongeViewModel.class);
        congeViewModel.getAllConges().observe(getViewLifecycleOwner(), conges -> {
            adapter.submitList(conges);
            if (conges == null || conges.isEmpty()) {
                emptyStateLayout.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyStateLayout.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fab_add_conge);
        fab.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_view, new AddCongeFragment())
                    .addToBackStack(null)
                    .commit();
        });

        adapter.setOnItemClickListener(this::showStatusUpdateDialog);

        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0,
                ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Conge conge = adapter.getCurrentList().get(position);

                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer la demande")
                        .setMessage("Êtes-vous sûr de vouloir supprimer cette demande de congé ?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            congeViewModel.delete(conge);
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

        emptyStateIcon.setImageResource(android.R.drawable.ic_menu_today);
        emptyStateText.setText("Aucune demande de congé trouvée. Appuyez sur '+' pour en ajouter une.");
    }

    private void showStatusUpdateDialog(final Conge conge) {
        // Only RH or Chef can update status
        // In a real app, this logic would be based on the current user's role
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Mettre à jour le statut");

        final String[] statuses = getResources().getStringArray(R.array.conge_statuts);
        builder.setItems(statuses, (dialog, which) -> {
            String newStatus = statuses[which];
            conge.statut = newStatus;
            congeViewModel.update(conge);
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
