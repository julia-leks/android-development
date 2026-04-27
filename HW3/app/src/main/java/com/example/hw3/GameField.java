package com.example.hw3;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import androidx.annotation.Nullable;

import java.util.Random;

public class GameField extends SurfaceView implements SurfaceHolder.Callback, Runnable {

    private Bird bird;
    private Enemy enemy;

    private SurfaceHolder holder;
    private Thread gameThread;
    private boolean running = false;

    private Context context;
    private int score = 0;
    private Random random = new Random();

    public GameField(Context context, @Nullable android.util.AttributeSet attrs) {
        super(context, attrs);

        this.context = context;
        holder = getHolder();
        holder.addCallback(this);

        setFocusable(true);
    }

    public int getScore() {
        return score;
    }

    @Override
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        resume();
    }

    @Override
    public void surfaceChanged(SurfaceHolder surfaceHolder, int format, int width, int height) {
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        pause();
    }

    @Override
    public void run() {
        while (running) {
            update();
            drawGame();

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void update() {
        if (bird == null) {
            bird = new Bird(300, 300, getResources());
            bird.setXY(300, 300);
        }

        if (enemy == null || enemy.getCenterX() < -200) {
            enemy = new Enemy(1000, random.nextInt(800), getResources());
        }

        if (bird.intersect(enemy)) {
            score++;
            enemy = new Enemy(1000, random.nextInt(800), getResources());
        }

        bird.move();
        enemy.move();
    }

    private void drawGame() {
        if (!holder.getSurface().isValid()) {
            return;
        }

        Canvas canvas = holder.lockCanvas();

        if (canvas != null) {
            canvas.drawColor(android.graphics.Color.WHITE);

            if (bird != null) {
                bird.draw(canvas);
            }

            if (enemy != null) {
                enemy.draw(canvas);
            }

            holder.unlockCanvasAndPost(canvas);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (bird != null) {
            bird.setXY((int) event.getX(), (int) event.getY());
        }

        return true;
    }

    public void pause() {
        saveGame();

        running = false;

        if (gameThread != null) {
            try {
                gameThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void resume() {
        loadGame();

        if (!running) {
            running = true;
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    private void saveGame() {
        if (bird == null) {
            return;
        }

        SharedPreferences sp = context.getSharedPreferences("BIRD", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        editor.putInt("BirdX", bird.getCenterX());
        editor.putInt("BirdY", bird.getCenterY());
        editor.putInt("Score", score);

        editor.apply();
    }

    private void loadGame() {
        SharedPreferences sp = context.getSharedPreferences("BIRD", Context.MODE_PRIVATE);

        int birdX = sp.getInt("BirdX", 300);
        int birdY = sp.getInt("BirdY", 300);

        score = sp.getInt("Score", 0);

        bird = new Bird(birdX, birdY, getResources());
        bird.setXY(birdX, birdY);
    }
}