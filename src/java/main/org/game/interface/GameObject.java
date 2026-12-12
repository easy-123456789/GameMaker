package org.gamemaker.interfaces;
import org.gamemaker.classes.Vec2;
public interface GameObject {
  Vec2 position = new Vec2(0, 0);
  double vx;
  double vy;
  int width;
  int height;
  void tick(float delta){}
}
