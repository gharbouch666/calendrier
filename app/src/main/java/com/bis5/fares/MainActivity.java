package com.bis5.fares;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.bis5.fares.ui.conges.CongeListFragment;
import com.bis5.fares.ui.groupes.GroupeListFragment;
import com.bis5.fares.ui.home.HomeFragment;
import com.bis5.fares.ui.profil.ProfilFragment;
import com.bis5.fares.ui.taches.TacheListFragment;
import com.bis5.fares.ui.utilisateurs.UtilisateurListFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private String currentUserRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get user role from LoginActivity
        Intent intent = getIntent();
        currentUserRole = intent.getStringExtra("USER_ROLE");
        if (currentUserRole == null) {
            // Default to a role if not passed, for safety
            currentUserRole = "Employé";
        }

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        setupRoleBasedNavigation(bottomNav);

        // Load the home fragment by default
        if (savedInstanceState == null) {
            HomeFragment homeFragment = HomeFragment.newInstance(currentUserRole);
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container_view, homeFragment).commit();
            bottomNav.setSelectedItemId(R.id.navigation_home);
        }
    }

    private void setupRoleBasedNavigation(BottomNavigationView bottomNav) {
        bottomNav.getMenu().clear(); // Clear existing menu

        switch (currentUserRole) {
            case "RH":
                bottomNav.inflateMenu(R.menu.bottom_nav_menu_rh);
                break;
            case "Chef":
                bottomNav.inflateMenu(R.menu.bottom_nav_menu_chef);
                break;
            case "Employé":
                bottomNav.inflateMenu(R.menu.bottom_nav_menu_employe);
                break;
        }

        bottomNav.setOnNavigationItemSelectedListener(navListener);
    }

    private BottomNavigationView.OnNavigationItemSelectedListener navListener = item -> {
        Fragment selectedFragment = null;
        int itemId = item.getItemId();

        if (itemId == R.id.navigation_home) {
            selectedFragment = HomeFragment.newInstance(currentUserRole);
        } else if (itemId == R.id.navigation_utilisateurs) {
            selectedFragment = new UtilisateurListFragment();
        } else if (itemId == R.id.navigation_taches || itemId == R.id.navigation_mes_taches) {
            selectedFragment = new TacheListFragment();
        } else if (itemId == R.id.navigation_groupes) {
            selectedFragment = new GroupeListFragment();
        } else if (itemId == R.id.navigation_conges) {
            selectedFragment = new CongeListFragment();
        } else if (itemId == R.id.navigation_profil) {
            selectedFragment = new ProfilFragment();
        }

        if (selectedFragment != null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container_view, selectedFragment).commit();
        }
        return true;
    };
}
