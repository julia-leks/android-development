package com.example.hw2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;


import java.util.LinkedList;

public class Enemy extends Unit {
    private Bitmap bird = null;
    private LinkedList<Rect> list = new LinkedList<>();
    private Rect dist;

    public Enemy(int x, int y, Resources resources) {
        this.x = x;
        this.y = y;
        bird = BitmapFactory.decodeResource(resources, R.drawable.twitter2);
        int width = bird.getWidth();
        int height = bird.getHeight();
        list.add(new Rect(0, 0, width, height));
        dist = new Rect(x, y, x + 200, y + 200);

    }

    @Override
    public void draw(Canvas canvas) {
        canvas.drawBitmap(bird, list.getFirst(), dist, new Paint());
        list.addLast(list.getFirst());
        list.removeFirst();
    }

    @Override
    public void move() {
        dist.left -= 10;
        dist.right -= 10;
    }

    public int getCenterX() {
        return dist.centerX();
    }

    public int getCenterY() {
        return dist.centerY();
    }

    public int getRadius() {
        return (dist.right - dist.left) / 2;
    }
}
