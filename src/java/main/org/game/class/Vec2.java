package org.gamemaker.classes;

public class Vec2 {
  double x = 0;
  double y = 0;
  
  Vec2(double newX, double newY){
    x = newX;
    y = newY;
  }
  void scale(int s1, int s2){
    x *= s1;
    y *= s2;
  }
  void scale(int s1){
    x *= s1;
    y *= s1;
  }
  void add(Vec2 other){
    x += other.x;
    y += other.y;
  }
}
