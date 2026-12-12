package org.gamemaker.engine;

import org.gamemaker.interfaces.*;
import java.util.ArrayList;
public class World {
  int gravity = 0;
  long start = System.currentTimeMillis();
  long end = System.currentTimeMillis();
  ArrayList<GameObject> objects = new ArrayList<>();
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
    for(object : objects){
      object.tick();
    }
    object.vy += gravity;
  }
}
