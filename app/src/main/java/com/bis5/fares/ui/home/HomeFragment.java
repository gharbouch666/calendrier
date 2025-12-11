package com.bis5.fares.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.bis5.fares.R;
import com.bis5.fares.ui.conges.CongeViewModel;
import com.bis5.fares.ui.taches.TacheViewModel;
import com.bis5.fares.ui.utilisateurs.UtilisateurViewModel;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private static final String ARG_USER_ROLE = "user_role";
    private String currentUserRole;

    private RecyclerView recyclerView;
    private DashboardAdapter adapter;
    private List<DashboardItem> dashboardItems = new ArrayList<>();

    private UtilisateurViewModel utilisateurViewModel;
    private TacheViewModel tacheViewModel;
    private CongeViewModel congeViewModel;

    public static HomeFragment newInstance(String userRole) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USER_ROLE, userRole);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            currentUserRole = getArguments().getString(ARG_USER_ROLE);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupRecyclerView(view);
        setupViewModels();
    }

    private void setupRecyclerView(View view) {
        recyclerView = view.findViewById(R.id.recyclerViewDashboard);
        adapter = new DashboardAdapter(dashboardItems);
        recyclerView.setAdapter(adapter);
    }

    private void setupViewModels() {
        utilisateurViewModel = new ViewModelProvider(this).get(UtilisateurViewModel.class);
        tacheViewModel = new ViewModelProvider(this).get(TacheViewModel.class);
        congeViewModel = new ViewModelProvider(this).get(CongeViewModel.class);

        // Observe all data sources and update the dashboard whenever any of them change.
        utilisateurViewModel.getAllUtilisateurs().observe(getViewLifecycleOwner(), users -> updateDashboard());
        tacheViewModel.getAllTaches().observe(getViewLifecycleOwner(), taches -> updateDashboard());
        congeViewModel.getAllConges().observe(getViewLifecycleOwner(), conges -> updateDashboard());
    }

    private void updateDashboard() {
        if (currentUserRole == null) return;

        dashboardItems.clear();

        List<com.bis5.fares.data.model.Utilisateur> users = utilisateurViewModel.getAllUtilisateurs().getValue();
        List<com.bis5.fares.data.model.Tache> taches = tacheViewModel.getAllTaches().getValue();
        List<com.bis5.fares.data.model.Conge> conges = congeViewModel.getAllConges().getValue();

        if (users == null || taches == null || conges == null) return;

        switch (currentUserRole) {
            case "RH":
                int userCount = users.size();
                long pendingConges = conges.stream().filter(c -> "En attente".equals(c.statut)).count();
                int totalTaches = taches.size();
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_myplaces, "Nombre Users", String.valueOf(userCount)));
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_today, "Congés en attente", String.valueOf(pendingConges)));
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_agenda, "Tâches globales", String.valueOf(totalTaches)));
                break;
            case "Chef":
                long tachesAValider = taches.stream().filter(t -> "En cours".equals(t.statut)).count();
                long congesAApprouver = conges.stream().filter(c -> "En attente".equals(c.statut)).count();
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_agenda, "Tâches à valider", String.valueOf(tachesAValider)));
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_today, "Congés à approuver", String.valueOf(congesAApprouver)));
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_share, "Groupes actifs", "0")); // Placeholder
                break;
            case "Employé":
                int currentUserId = 1; // Placeholder
                long mesTaches = taches.stream().filter(t -> t.utilisateurId != null && t.utilisateurId == currentUserId && !"Terminée".equals(t.statut)).count();
                long tachesEnRetard = taches.stream().filter(t -> t.utilisateurId != null && t.utilisateurId == currentUserId && t.dateEcheance < System.currentTimeMillis() && !"Terminée".equals(t.statut)).count();
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_agenda, "Mes tâches actives", String.valueOf(mesTaches)));
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_close_clear_cancel, "Tâches en retard", String.valueOf(tachesEnRetard)));
                dashboardItems.add(new DashboardItem(android.R.drawable.ic_menu_today, "Congés restants", "N/A")); // Placeholder
                break;
        }

        adapter.notifyDataSetChanged();
    }
}
