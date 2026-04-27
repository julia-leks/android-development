package com.example.hw2;

import android.graphics.Canvas;

public abstract class Unit {
    protected int x, y;
    public abstract void draw(Canvas canvas);
    public abstract void move();
    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public abstract int getCenterX();
    public abstract int getCenterY();
    public abstract int getRadius();
    public boolean intersect(Unit unit) {
        int dx = this.getCenterX() - unit.getCenterX();
        int dy = this.getCenterY() - unit.getCenterY();

        int distance = (int) Math.sqrt(dx * dx + dy * dy);

        return distance <= this.getRadius() + unit.getRadius();
    }
}
