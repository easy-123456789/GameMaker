package org.gamemaker.engine;
import org.gamemaker.interfaces.*;
import java.util.ArrayList;
public class World {
  int gravity = 0;
  ArrayList<GameObject> objects = new ArrayList<>();
  World(int gravityIntensity){
    gravity = gravityIntensity;
  }
  void tick(){
    for(object : objects){
      object.tick();
    }
    object.vy += gravity;
  }
}
