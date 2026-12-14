package org.gamemaker.classes;

public class GameObjectCircle extends GameObject{
    public float radius;
    public boolean collides(GameObjectCircle a, GameObjectCircle b){
      float dis = Math.sqrt(Math.pow(a.position.y - b.position.y, 2) + Math.pow(a.position.x - b.position.y, 2));
      return dis < a.radius + b.radius;
    }
    
}
