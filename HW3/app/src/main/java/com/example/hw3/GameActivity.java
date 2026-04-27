package com.example.hw3;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity implements View.OnClickListener {

    private GameField gameField;
    private TextView tvScore;

    private CountDownTimer scoreTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game2);

        gameField = findViewById(R.id.gameField);
        tvScore = findViewById(R.id.tvScore);

        findViewById(R.id.btnBack).setOnClickListener(this);

        scoreTimer = new CountDownTimer(Integer.MAX_VALUE, 200) {
            @Override
            public void onTick(long millisUntilFinished) {
                tvScore.setText(String.valueOf(gameField.getScore()));
            }

            @Override
            public void onFinish() {
            }
        };

        scoreTimer.start();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnBack) {
            finish();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (gameField != null) {
            gameField.pause();
        }

        if (scoreTimer != null) {
            scoreTimer.cancel();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (gameField != null) {
            gameField.resume();
        }

        if (scoreTimer != null) {
            scoreTimer.start();
        }
    }
}