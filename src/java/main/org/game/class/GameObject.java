package org.gamemaker.classes;
import org.gamemaker.classes.*;
public class GameObject {
  Vec2 position = new Vec2(0, 0);
  boolean collides = true;
  float restitution;
  float friction;
  float mass = 1;
  double vx;
  double vy;
  int width;
  int height;
  void tick(float delta){
    x += vx;
    y += vy;
  }
}
