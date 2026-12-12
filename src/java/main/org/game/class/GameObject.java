package org.gamemaker.classes;

public class GameObject {
    public Vec2 position = new Vec2(0, 0);
    public boolean collides = true;
    public double restitution;
    public double friction;
    public double mass = 1;
    public double vx;
    public double vy;
    public int width;
    public int height;

    public void tick(double deltaSeconds) {
        position.x += vx * deltaSeconds;
        position.y += vy * deltaSeconds;
    }
}
