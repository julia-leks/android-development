package com.example.hw2;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity implements View.OnClickListener {

    GameField gameField;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game2);
        gameField = findViewById(R.id.gameField);
        TextView tvScore = findViewById(R.id.tvScore);
        new CountDownTimer(Integer.MAX_VALUE,200){
            @Override
            public void onTick(long millisUntilFinished) {
                tvScore.setText(gameField.getScore() + "");
            }
            @Override
            public void onFinish() {

            }
        }.start();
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
        gameField.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        gameField.resume();
    }

}