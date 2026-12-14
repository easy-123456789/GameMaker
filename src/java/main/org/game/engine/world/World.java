package org.gamemaker.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.gamemaker.classes.GameObject;

class WorldThread extends Thread {
    World world;
    public WorldThread(World world){
        this.world = world;
    }
    public void run(){
        this.world.update(world);
    }
}
public class World {
  WorldThread thread;
    private final double gravity;
    double nowMillis = System.currentTimeMillis();
    double lastMillis = System.currentTimeMillis();
    private final List<GameObject> objects = new ArrayList<>();

    public World(double gravity) {
      this.gravity = gravity;
        
      this.thread = new WorldThread(this);
      this.thread.start();
    }
    public void update() {
        running = true;
        long previousTime = System.nanoTime();

        while (running) {
            long currentTime = System.nanoTime();
            double deltaSeconds =
                (currentTime - previousTime) / 1_000_000_000.0;
            previousTime = currentTime;

            tick(deltaSeconds);
    }
}
    public void addObject(GameObject object) {
        objects.add(Objects.requireNonNull(object, "object"));
    }
    
    public void tick(double deltaSeconds) {
        for (GameObject object : objects) {
            object.vy += gravity * deltaSeconds;
            object.tick(deltaSeconds);
        }

        for (int i = 0; i < objects.size(); i++) {
            for (int j = i + 1; j < objects.size(); j++) {
                GameObject a = objects.get(i);
                GameObject b = objects.get(j);

                if (a.collides && b.collides && collides(a, b)) {
                    resolveCollision(a, b);
                }
            }
        }
    }

    public static boolean collides(GameObject a, GameObject b) {
        retturn a.collides(b);
        
    }

    private static void resolveCollision(GameObject a, GameObject b) {
        double overlapX = Math.min(a.position.x + a.width, b.position.x + b.width)
                       - Math.max(a.position.x, b.position.x);
        double overlapY = Math.min(a.position.y + a.height, b.position.y + b.height)
                       - Math.max(a.position.y, b.position.y);

        double invA = a.mass > 0 ? 1.0 / a.mass : 0;
        double invB = b.mass > 0 ? 1.0 / b.mass : 0;
        double invTotal = invA + invB;
        if (invTotal == 0) return;

        boolean useX = overlapX < overlapY;
        double nx = useX ? (a.position.x < b.position.x ? 1 : -1) : 0;
        double ny = useX ? 0 : (a.position.y < b.position.y ? 1 : -1);
        double overlap = useX ? overlapX : overlapY;

        a.position.x -= nx * overlap * invA / invTotal;
        a.position.y -= ny * overlap * invA / invTotal;
        b.position.x += nx * overlap * invB / invTotal;
        b.position.y += ny * overlap * invB / invTotal;

        double relativeVelocity = (b.vx - a.vx) * nx + (b.vy - a.vy) * ny;
        if (relativeVelocity >= 0) return;

        double restitution = Math.max(0, Math.min(1,
            Math.min(a.restitution, b.restitution)));
        double impulse = -(1 + restitution) * relativeVelocity / invTotal;

        a.vx -= impulse * invA * nx;
        a.vy -= impulse * invA * ny;
        b.vx += impulse * invB * nx;
        b.vy += impulse * invB * ny;
    }
}
