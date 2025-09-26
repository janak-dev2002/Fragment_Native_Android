package com.example.fragment.viewmodel_demo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.fragment.R;

public class ViewModelDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewmodel_demo);

        if (savedInstanceState == null) {
            // Add the ViewModelDemoFragment to the container
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            ViewModelDemoFragment fragment = new ViewModelDemoFragment();
            // R.id.fragment_container_view_viewmodel_demo is the ID from activity_viewmodel_demo.xml
            fragmentTransaction.add(R.id.fragment_container_view_viewmodel_demo, fragment);
            fragmentTransaction.commit();
        }
    }
}
