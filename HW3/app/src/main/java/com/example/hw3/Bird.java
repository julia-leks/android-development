package com.example.hw3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;


import java.util.LinkedList;

public class Bird extends Unit{
    private Bitmap bird = null;
    private LinkedList<Rect> list = new LinkedList<>();
    private Rect dist;
    public Bird(int x, int y, Resources resources) {
        this.x = x;
        this.y = y;

        bird = BitmapFactory.decodeResource(resources, R.drawable.twitter);

        if (bird == null) {
            throw new RuntimeException("Картинка twitter не найдена в res/drawable");
        }
        int width = bird.getWidth();
        int height = bird.getHeight();
        list.add(new Rect(0, 0, width, height));
        dist = new Rect(x, y, x + 200, y + 200);
    }

    public void draw(Canvas canvas) {
        canvas.drawBitmap(bird, list.getFirst(), dist, new Paint());
        list.addLast(list.getFirst());
        list.removeFirst();
    }

    public void move() {
        if (Math.abs(dist.centerX() - x) < 6) {
        } else if (dist.centerX() > x) {
            dist.left -= 10;
            dist.right -= 10;
        } else {
            dist.left += 10;
            dist.right += 10;
        }

        if (Math.abs(dist.centerY() - y) < 6) {
        } else if (dist.centerY() > y) {
            dist.top -= 10;
            dist.bottom -= 10;
        } else {
            dist.top += 10;
            dist.bottom += 10;
        }
    }
    public int getCenterX() {
        return dist.centerX();
    }
    public int getCenterY() {
        return dist.centerY();
    }
    public int getRadius(){
        return (dist.right - dist.left)/2;
    }
}