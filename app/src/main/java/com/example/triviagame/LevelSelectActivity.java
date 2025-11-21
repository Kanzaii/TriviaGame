package com.example.triviagame;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class LevelSelectActivity extends AppCompatActivity {

    Button[] levelButtons = new Button[10];
    int maxLevelUnlocked = 1;

    ActivityResultLauncher<Intent> triviaLauncher;

    // 🎵 MediaPlayer for background music 3
    private MediaPlayer levelMusic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level_select);

        // Initialize background music for level select
        levelMusic = MediaPlayer.create(this, R.raw.backgroud_music);
        levelMusic.setLooping(true);
        levelMusic.start();

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(LevelSelectActivity.this, MainActivity.class);
            // Optional: clear the activity stack so MainActivity is not duplicated
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish(); // Close LevelSelectActivity
        });

        // Initialize buttons
        levelButtons[0] = findViewById(R.id.btnLevel1);
        levelButtons[1] = findViewById(R.id.btnLevel2);
        levelButtons[2] = findViewById(R.id.btnLevel3);
        levelButtons[3] = findViewById(R.id.btnLevel4);
        levelButtons[4] = findViewById(R.id.btnLevel5);
        levelButtons[5] = findViewById(R.id.btnLevel6);
        levelButtons[6] = findViewById(R.id.btnLevel7);
        levelButtons[7] = findViewById(R.id.btnLevel8);
        levelButtons[8] = findViewById(R.id.btnLevel9);
        levelButtons[9] = findViewById(R.id.btnLevel10);

        // Setup launcher to get result from TriviaActivity
        triviaLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if(result.getResultCode() == RESULT_OK) {
                        int levelCompleted = result.getData().getIntExtra("LEVEL_COMPLETED", 1);
                        if(levelCompleted < 10) {
                            maxLevelUnlocked = levelCompleted + 1;
                            levelButtons[maxLevelUnlocked - 1].setEnabled(true);
                        }
                    }
                });

        for(int i = 0; i < levelButtons.length; i++) {
            int finalI = i;
            levelButtons[i].setOnClickListener(v -> {
                Intent intent = new Intent(LevelSelectActivity.this, TriviaActivity.class);
                intent.putExtra("LEVEL", finalI + 1);
                triviaLauncher.launch(intent);
            });
            // Enable only unlocked levels
            if(i >= maxLevelUnlocked) {
                levelButtons[i].setEnabled(false);
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (levelMusic != null && levelMusic.isPlaying()) {
            levelMusic.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (levelMusic != null) {
            levelMusic.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (levelMusic != null) {
            levelMusic.stop();
            levelMusic.release();
            levelMusic = null;
        }
    }
}
