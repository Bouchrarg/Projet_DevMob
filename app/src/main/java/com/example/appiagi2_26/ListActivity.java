package com.example.appiagi2_26;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ListView listView = findViewById(R.id.PaysListId);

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
                "Suisse"
        };
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        pays
                );
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String paysChoisi = pays[position];

            Toast.makeText(
                    this,
                    "Pays choisi : " + paysChoisi,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}