package org.gamemaker.engine;

import org.gamemaker.interfaces.*;
import java.util.ArrayList;
public class World {
  int gravity = 0;
  long start = System.currentTimeMillis();
  long end = System.currentTimeMillis();
  static ArrayList<GameObject> objects = new ArrayList<>();
  World(int gravityIntensity){
    gravity = gravityIntensity;
  }
  void update(){
    float delta = end - start;
    tick(delta);
    end = System.currentTimeMillis();
    start = System.currentTimeMillis();
  }
  void tick(float delta){
    for(GameObject object : World.objects){
      object.tick();
    }
    object.vy += gravity;
  }
  public boolean collides(GameObject o1, GameObject o2) {
    boolean X = 
      o1.position.x < o2.position.x + b.width &&
      o1.position.x + o1.width > b.position.x;
    boolean Y = 
      o1.position.y < b.position.y + b.height &&
      o1.position.y + o1.height > b.position.y;
    return X && Y;
  }
}
