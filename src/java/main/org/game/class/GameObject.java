package org.gamemaker.interfaces;
import org.gamemaker.classes.Vec2;
public class GameObject {
  Vec2 position = new Vec2(0, 0);
  float restitution;
  float friction;
  float mass;
  double vx;
  double vy;
  int width;
  int height;
  void tick(float delta){
    
  }
}
