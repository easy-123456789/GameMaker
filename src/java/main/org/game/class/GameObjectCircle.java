package org.gamemaker.classes;

public class GameObjectCircle extends GameObject{
    public float radius;
    public boolean collides(GameObjectCircle a, GameObjectCircle b){
      float dis = Math.sqrt((a.position.y - b.position.y) ^ 2 + (a.position.x - b.position.y) ^ 2);
      return dis < a.radius + b.radius;
    }
    public void tick(double deltaSeconds) {
        position.x += vx * deltaSeconds;
        position.y += vy * deltaSeconds;
    }
}
