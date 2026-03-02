package com.example.appiagi2_26;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Atelier3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView ActId = findViewById(R.id.ActID);
        ActId.setText("Atelier 3 , Activité 11 , Partie 1");

        ImageButton btnCat = findViewById(R.id.CatBtn);

        btnCat.setOnClickListener(v -> {
            MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.chat);
            mediaPlayer.start();
        });
        ImageButton btnDog = findViewById(R.id.DogBtn);

        btnDog.setOnClickListener(v -> {
            MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.chien);
            mediaPlayer.start();
        });

    }
}