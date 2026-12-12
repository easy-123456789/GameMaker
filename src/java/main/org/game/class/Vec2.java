package org.gamemaker.classes;

public class Vec2 {
    public double x;
    public double y;

    public Vec2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void scale(double scaleX, double scaleY) {
        x *= scaleX;
        y *= scaleY;
    }

    public void scale(double scale) {
        x *= scale;
        y *= scale;
    }

    public void add(Vec2 other) {
        x += other.x;
        y += other.y;
    }
}
