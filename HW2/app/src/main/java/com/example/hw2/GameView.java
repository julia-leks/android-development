package com.example.hw2;

import android.content.Context;
import android.graphics.Canvas;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;


public class GameView extends View {
    Bird bird = new Bird(300,300,getResources());

    public GameView(Context context) {
        super(context);
        new CountDownTimer(Integer.MAX_VALUE, 20) {
            public void onTick(long millisUntilFinished) {
                bird.move();
                invalidate();
            }

            public void onFinish() {
            }
        }.start();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        bird.draw(canvas);
    }

    public boolean onTouchEvent(MotionEvent event) {
        bird.setXY((int)event.getX(), (int)event.getY());
        return true;
    }
}