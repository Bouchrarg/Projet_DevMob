package com.example.appiagi2_26;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class GridActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grid);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnAdd = findViewById(R.id.btnAdd);

        GridView paysGrid = findViewById(R.id.PaysGridView);
        ArrayList<String> paysList =  new ArrayList<>();
        String[] pays = {
                "France","Allemagne","Italie","Espagne",
                "Portugal","Belgique","Suisse","Autriche",
                "Maroc","Algérie","Tunisie","Égypte",
                "USA","Canada","Mexique","Brésil",
                "Argentine","Chili","Colombie","Pérou",
                "Chine","Japon","Corée","Inde",
                "Pakistan","Australie","Nouvelle-Zélande",
                "Turquie","Grèce","Russie","Ukraine",
                "Norvège","Suède","Finlande","Danemark",
                "Pologne","Hongrie","Roumanie","Thaïlande"
        };
        ArrayAdapter<String> adapter ;
        paysList.addAll(Arrays.asList(pays));
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                paysList
        );

        paysGrid.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Ajouter un pays");

            EditText input = new EditText(this);
            builder.setView(input);

            builder.setPositiveButton("Ajouter", (dialog, which) -> {
                paysList.add(input.getText().toString());
                adapter.notifyDataSetChanged();
            });

            builder.setNegativeButton("Annuler", null);
            builder.show();
        });

        paysGrid.setOnItemClickListener((parent, view, position, id) -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Modifier pays");

            EditText input = new EditText(this);
            input.setText(paysList.get(position));
            builder.setView(input);

            builder.setPositiveButton("Modifier", (dialog, which) -> {
                paysList.set(position, input.getText().toString());
                adapter.notifyDataSetChanged();
            });

            builder.show();
        });
        paysGrid.setOnItemLongClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(this)
                    .setTitle("Supprimer")
                    .setMessage("Voulez-vous supprimer ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        paysList.remove(position);
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("Non", null)
                    .show();

            return true;
        });

    }
}