package com.example.fragment.with_nav_graph;

import android.os.Bundle;
import android.util.Log; // Added for logging in case of issue

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment; // Added import
import androidx.navigation.ui.NavigationUI;
// import androidx.navigation.Navigation; // Removed as findNavController(Activity, int) is replaced

import com.example.fragment.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NaveGraphActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_nave_graph); // Make sure this layout has the NavHostFragment

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNavigationView = findViewById(R.id.bottom_nav);

        // Corrected way to get NavController
        // Ensure that R.id.fragment_container_nav_graph is the ID of your NavHostFragment in the layout
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.fragment_container_nav_graph);

        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            NavigationUI.setupWithNavController(bottomNavigationView, navController);
        } else {
            // This means the NavHostFragment was not found.
            // Check your activity_nave_graph.xml to ensure a FragmentContainerView
            // with android:id="@+id/fragment_container_nav_graph" and
            // android:name="androidx.navigation.fragment.NavHostFragment" exists.
            Log.e("NaveGraphActivity", "NavHostFragment not found with ID R.id.fragment_container_nav_graph. " +
                                       "Navigation will not be set up for BottomNavigationView.");
        }
    }
}
