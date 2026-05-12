package com.example.lab18_ibtissam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private CounterViewModel viewModelIbtissam;
    private TextView tvCountIbtissam;
    private Button btnIncrIbtissam, btnDecrIbtissam, btnResetIbtissam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison des vues personnalisées (IDs mis à jour pour correspondre au layout)
        tvCountIbtissam = findViewById(R.id.tvCountIbtissam);
        btnIncrIbtissam = findViewById(R.id.btnIncrementIbtissam);
        btnDecrIbtissam = findViewById(R.id.btnDecrementIbtissam);
        btnResetIbtissam = findViewById(R.id.btnResetIbtissam);

        // Initialisation du ViewModel
        viewModelIbtissam = new ViewModelProvider(this).get(CounterViewModel.class);

        // Observation du LiveData
        viewModelIbtissam.getCountIbtissam().observe(this, newCount -> {
            tvCountIbtissam.setText(String.valueOf(newCount));
        });

        // Actions
        btnIncrIbtissam.setOnClickListener(v -> viewModelIbtissam.incrementerIbtissam());
        btnDecrIbtissam.setOnClickListener(v -> viewModelIbtissam.decrementerIbtissam());
        btnResetIbtissam.setOnClickListener(v -> viewModelIbtissam.reinitialiserIbtissam());
    }
}
