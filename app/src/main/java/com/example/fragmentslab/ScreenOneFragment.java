package com.example.fragmentslab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ScreenOneFragment extends Fragment {

    private TextView message;
    private Button actionBtn;

    public ScreenOneFragment() {
        // obligatoire
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.screen_one_layout, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        message = view.findViewById(R.id.txtMessage);
        actionBtn = view.findViewById(R.id.btnAction);

        actionBtn.setOnClickListener(v -> {
            message.setText("Hello from Screen 1 !");
        });
    }
}