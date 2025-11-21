package com.example.triviagame;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TriviaActivity extends AppCompatActivity {

    TextView tvQuestion, tvLives, tvLevel;
    Button btnA, btnB, btnC, btnD;

    String question;
    String[] options;
    String correctAnswer;
    int level;
    int lives = 2; // Player has 2 tries

    // 🎵 New MediaPlayer for background music
    private MediaPlayer triviaMusic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trivia);

        // Initialize background music for trivia
        triviaMusic = MediaPlayer.create(this, R.raw.backgroundmusic3);
        triviaMusic.setLooping(true);
        triviaMusic.start();

        tvQuestion = findViewById(R.id.tvQuestion);
        tvLives = findViewById(R.id.tvLives);
        tvLevel = findViewById(R.id.tvLevel);

        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);

        // Get level from intent
        level = getIntent().getIntExtra("LEVEL", 1);
        tvLevel.setText("Level " + level);

        loadQuestion(level);
        updateLivesText();

        btnA.setOnClickListener(v -> checkAnswer(btnA.getText().toString()));
        btnB.setOnClickListener(v -> checkAnswer(btnB.getText().toString()));
        btnC.setOnClickListener(v -> checkAnswer(btnC.getText().toString()));
        btnD.setOnClickListener(v -> checkAnswer(btnD.getText().toString()));
    }

    private void loadQuestion(int level) {
        switch(level) {
            case 1:
                question = "Which country invented pizza?";
                options = new String[]{"France", "Italy", "USA", "Greece"};
                correctAnswer = "Italy";
                break;
            case 2:
                question = "Capital of France?";
                options = new String[]{"London", "Berlin", "Paris", "Madrid"};
                correctAnswer = "Paris";
                break;
            case 3:
                question = "Which planet is known as the Red Planet?";
                options = new String[]{"Earth", "Mars", "Jupiter", "Venus"};
                correctAnswer = "Mars";
                break;
            case 4:
                question = "What is the fastest land animal?";
                options = new String[]{"Horse", "Cheetah", "Kangaroo", "Greyhound"};
                correctAnswer = "Cheetah";
                break;
            case 5:
                question = "What is the largest ocean on Earth?";
                options = new String[]{"Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Arctic Ocean"};
                correctAnswer = "Pacific Ocean";
                break;
            case 6:
                question = "Which famous scientist developed the theory of relativity?";
                options = new String[]{"Isaac Newton", "Albert Einstein", "Galileo Galilei", "Nikola Tesla"};
                correctAnswer = "Albert Einstein";
                break;
            case 7:
                question = "Which continent is the Sahara Desert located in?";
                options = new String[]{"Asia", "Africa", "Australia", "South America"};
                correctAnswer = "Africa";
                break;
            case 8:
                question = "Which is the longest river in the world?";
                options = new String[]{"Amazon River", "Nile River", "Yangtze River", "Mississippi River"};
                correctAnswer = "Amazon River";
                break;
            case 9:
                question = "What is the national sport of Japan?";
                options = new String[]{"Karate", "Sumo Wrestling", "Baseball", "Judo"};
                correctAnswer = "Sumo Wrestling";
                break;
            case 10:
                question = "Which is the hardest natural substance on Earth?";
                options = new String[]{"Gold", "Quartz", "Steel", "Diamond"};
                correctAnswer = "Diamond";
                break;
        }

        tvQuestion.setText(question);
        btnA.setText(options[0]);
        btnB.setText(options[1]);
        btnC.setText(options[2]);
        btnD.setText(options[3]);
    }

    private void updateLivesText() {
        tvLives.setText("Lives: " + lives);
    }

    private void checkAnswer(String selectedAnswer) {
        if(selectedAnswer.equals(correctAnswer)) {
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent();
            intent.putExtra("LEVEL_COMPLETED", level);
            setResult(RESULT_OK, intent);
            finish(); // Return to LevelSelectActivity
        } else {
            lives--;
            if (lives > 0) {
                Toast.makeText(this, "Wrong! Try again. Lives left: " + lives, Toast.LENGTH_SHORT).show();
            } else {
                // Show Game Over screen
                Intent gameOverIntent = new Intent(this, GameOverActivity.class);
                startActivity(gameOverIntent);
                finish(); // Close current trivia activity
            }
            updateLivesText();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (triviaMusic != null && triviaMusic.isPlaying()) {
            triviaMusic.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (triviaMusic != null) {
            triviaMusic.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (triviaMusic != null) {
            triviaMusic.stop();
            triviaMusic.release();
            triviaMusic = null;
        }
    }
}
