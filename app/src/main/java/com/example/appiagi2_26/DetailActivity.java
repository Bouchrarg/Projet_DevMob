package com.example.appiagi2_26;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {
    ImageView image ;
    TextView description ;
    Button voiceBtn ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        image = findViewById(R.id.imageDetail);
        description = findViewById(R.id.textDetail);
        voiceBtn = findViewById(R.id.btnVoice);

        String tag = getIntent().getStringExtra("animal");
        showData(tag);
        voiceBtn.setOnClickListener(v -> playVoice(tag));
    }
    private void showData(String tag){

        switch(tag){

            case "chat":
                image.setImageResource(R.drawable.chat);
                description.setText(
                        "Cats are cute , if you hate cats don't come close to me ."
                );
                break;

            case "chien":
                image.setImageResource(R.drawable.chien);
                description.setText(
                        "Dogs may be loyal, but CATS have personalities. "
                );
                break;
        }
    }
    private void playVoice(String tag){

        int resId = getResources().getIdentifier(tag,"raw",getPackageName());


        MediaPlayer mediaPlayer = MediaPlayer.create(this,resId);

        mediaPlayer.start();

        mediaPlayer.setOnCompletionListener(mp -> mediaPlayer.release()
        );
    }

}