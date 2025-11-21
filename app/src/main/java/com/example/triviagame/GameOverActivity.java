package com.example.triviagame;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GameOverActivity extends AppCompatActivity {

    private MediaPlayer gameOverMusic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_over);


        gameOverMusic = MediaPlayer.create(this, R.raw.backgroundmusic4);
        gameOverMusic.setLooping(true);
        gameOverMusic.start();

        TextView tvGameOver = findViewById(R.id.tvGameOver);
        Button btnRestart = findViewById(R.id.btnRestart);
        Button btnMainMenu = findViewById(R.id.btnMainMenu);

        tvGameOver.setText("Game Over!");

        btnRestart.setOnClickListener(v -> {
            Intent intent = new Intent(GameOverActivity.this, LevelSelectActivity.class);
            intent.putExtra("RESET_TO_LEVEL", 1);
            startActivity(intent);
            finish();
        });

        btnMainMenu.setOnClickListener(v -> {
            Intent intent = new Intent(GameOverActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (gameOverMusic != null && gameOverMusic.isPlaying()) {
            gameOverMusic.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameOverMusic != null) {
            gameOverMusic.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameOverMusic != null) {
            gameOverMusic.stop();
            gameOverMusic.release();
            gameOverMusic = null;
        }
    }
}
