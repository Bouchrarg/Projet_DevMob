package com.example.appiagi2_26;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;

public class RecycleView extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<String> paysList;
    PaysAdapter adapter;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.recycle_view);

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        paysList = new ArrayList<>();

        String[] pays = {
                "France",
                "Allemagne",
                "Italie",
                "Espagne",
                "Maroc",
                "Algérie",
                "Tunisie",
                "Égypte",
                "Canada",
                "USA",
                "Brésil",
                "Argentine",
                "Chine",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Mexique",
                "Turquie",
                "Suisse","France",
                "Allemagne",
                "Italie",
                "Espagne",
                "Maroc",
                "Algérie",
                "Tunisie",
                "Égypte",
                "Canada",
                "USA",
                "Brésil",
                "Argentine",
                "Chine",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Mexique",
                "Turquie",
                "Suisse",
                "France",
                "Allemagne",
                "Italie",
                "Espagne",
                "Maroc",
                "Algérie",
                "Tunisie",
                "Égypte",
                "Canada",
                "USA",
                "Brésil",
                "Argentine",
                "Chine",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Mexique",
                "Turquie",
                "Suisse","France",
                "Allemagne",
                "Italie",
                "Espagne",
                "Maroc",
                "Algérie",
                "Tunisie",
                "Égypte",
                "Canada",
                "USA",
                "Brésil",
                "Argentine",
                "Chine",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Mexique",
                "Turquie",
                "Suisse",
                "France",
                "Allemagne",
                "Italie",
                "Espagne",
                "Maroc",
                "Algérie",
                "Tunisie",
                "Égypte",
                "Canada",
                "USA",
                "Brésil",
                "Argentine",
                "Chine",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Mexique",
                "Turquie",
                "Suisse","France",
                "Allemagne",
                "Italie",
                "Espagne",
                "Maroc",
                "Algérie",
                "Tunisie",
                "Égypte",
                "Canada",
                "USA",
                "Brésil",
                "Argentine",
                "Chine",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Mexique",
                "Turquie",
                "Suisse"
        };

        paysList.addAll(Arrays.asList(pays));

        adapter = new PaysAdapter(paysList, this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Ajouter
        btnAdd.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Ajouter pays");

            EditText input = new EditText(this);
            builder.setView(input);

            builder.setPositiveButton("Ajouter", (dialog, which) -> {
                paysList.add(input.getText().toString());
                adapter.notifyDataSetChanged();
            });

            builder.show();
        });
    }
}