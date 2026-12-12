package org.gamemaker.interfaces;
import org.gamemaker.classes.Vec2;
public interface GameObject {
  Vec2 position = new Vec2(0, 0);
  double vx;
  double vy;
  void tick(float delta){}
}
