package com.example.appiagi2_26;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class SpinnerActivity extends AppCompatActivity {
    ArrayList<String> paysList;
    ArrayAdapter<String> adapter;
    Button btnAdd, btnEdit, btnDelete;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_spinner);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Spinner spinner = findViewById(R.id.PaysSpinnerId);;
        paysList = new ArrayList<>();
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
        Button btnAdd, btnEdit, btnDelete;
        btnAdd = findViewById(R.id.btnAdd);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);

        ArrayAdapter<String> adapter;
        paysList.addAll(Arrays.asList(pays));
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                paysList
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinner.setAdapter(adapter);


        paysList = new ArrayList<>();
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
        btnEdit.setOnClickListener(v -> {

            int position = spinner.getSelectedItemPosition();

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
        btnDelete.setOnClickListener(v -> {

            int position = spinner.getSelectedItemPosition();

            paysList.remove(position);
            adapter.notifyDataSetChanged();
        });
    }
}