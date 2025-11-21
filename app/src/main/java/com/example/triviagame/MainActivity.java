package com.example.triviagame;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnStartGame, btnInstructions, btnExit;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        // Initialize background music
        mediaPlayer = MediaPlayer.create(this, R.raw.backgroudmusic2);
        mediaPlayer.setLooping(true); // loop the music
        mediaPlayer.start();

        btnStartGame = findViewById(R.id.btnStartGame);
        btnInstructions = findViewById(R.id.btnInstructions);
        btnExit = findViewById(R.id.btnExit);

        // Start Game -> Level Selection
        btnStartGame.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LevelSelectActivity.class);
            startActivity(intent);
        });

        // Instructions -> Show custom dialog
        btnInstructions.setOnClickListener(v -> {
            InstructionsDialog instructionsDialog = new InstructionsDialog();
            instructionsDialog.show(getSupportFragmentManager(), "InstructionsDialog");
        });

        // Exit App
        btnExit.setOnClickListener(v -> finish());
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null) {
            mediaPlayer.pause(); // pause when app is not visible
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mediaPlayer != null) {
            mediaPlayer.start(); // resume when app becomes visible
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
