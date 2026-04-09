package com.example.fragmentslab;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    private Button btnOne, btnTwo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnOne = findViewById(R.id.btnOne);
        btnTwo = findViewById(R.id.btnTwo);

        // Charger un fragment au démarrage
        if (savedInstanceState == null) {
            showFragment(new ScreenOneFragment(), false);
        }

        btnOne.setOnClickListener(v -> showFragment(new ScreenOneFragment(), true));
        btnTwo.setOnClickListener(v -> showFragment(new ScreenTwoFragment(), true));
    }

    private void showFragment(Fragment fragment, boolean saveState) {
        var transaction = getSupportFragmentManager().beginTransaction();

        transaction.replace(R.id.container, fragment);

        if (saveState) {
            transaction.addToBackStack("stack");
        }

        transaction.commit();
    }
}