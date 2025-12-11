package com.bis5.fares.ui.taches;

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
import com.bis5.fares.data.model.Tache;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class TacheListFragment extends Fragment {

    private TacheViewModel tacheViewModel;
    private View emptyStateLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_tache_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerview_taches);
        emptyStateLayout = view.findViewById(R.id.emptyStateLayout);
        final TacheListAdapter adapter = new TacheListAdapter();
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        setupEmptyState();

        tacheViewModel = new ViewModelProvider(this).get(TacheViewModel.class);
        tacheViewModel.getAllTaches().observe(getViewLifecycleOwner(), taches -> {
            adapter.submitList(taches);
            if (taches == null || taches.isEmpty()) {
                emptyStateLayout.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyStateLayout.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fab_add_tache);
        fab.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_view, new AddTacheFragment())
                    .addToBackStack(null)
                    .commit();
        });

        adapter.setOnItemClickListener(tache -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_view, EditTacheFragment.newInstance(tache))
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
                Tache tache = adapter.getCurrentList().get(position);

                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer la tâche")
                        .setMessage("Êtes-vous sûr de vouloir supprimer cette tâche ?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            tacheViewModel.delete(tache);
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

        emptyStateIcon.setImageResource(android.R.drawable.ic_menu_agenda);
        emptyStateText.setText("Aucune tâche trouvée. Appuyez sur '+' pour en ajouter une.");
    }
}
