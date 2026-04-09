package com.example.fragmentslab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ScreenTwoFragment extends Fragment {

    private TextView valueText;
    private SeekBar slider;
    private int currentValue = 0;

    private static final String SAVE_KEY = "value_key";

    public ScreenTwoFragment() {
        // obligatoire
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.screen_two_layout, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        valueText = view.findViewById(R.id.txtValue);
        slider = view.findViewById(R.id.seekControl);

        // Restaurer la valeur si rotation
        if (savedInstanceState != null) {
            currentValue = savedInstanceState.getInt(SAVE_KEY, 0);
        }

        slider.setProgress(currentValue);
        valueText.setText("Value : " + currentValue);

        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentValue = progress;
                valueText.setText("Value : " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(SAVE_KEY, currentValue);
    }
}