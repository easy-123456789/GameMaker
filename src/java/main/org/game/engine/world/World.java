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
    for (int i = 0; i < objects.size(); i++) {
    for (int j = i + 1; j < objects.size(); j++) {
        GameObject a = objects.get(i);
        GameObject b = objects.get(j);

        if (collides(a, b)) {
            let massRatio = a.mass / b.mass;
            if(a.mass > b.mass) b.vy = massRatio * -b.vy;
            if(b.mass > a.mass) a.vy = 1 / massRatio * -a.vy;
            if(b.mass == a.mass) a.vy = b.; b.vy = 0;
        }
    }
  }
  public static boolean collides(GameObject o1, GameObject o2) {
    boolean X = 
      o1.position.x < o2.position.x + o2.width &&
      o1.position.x + o1.width > o2.position.x;
    boolean Y = 
      o1.position.y < b.position.y + o2.height &&
      o1.position.y + o1.height > o2.position.y;
    return X && Y;
  }
}
