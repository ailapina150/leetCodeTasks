import org.example.RainWater;

import java.util.Random;

public enum TrafficLight {
    RED("Красный"),
    YELLOW("Желный"),
    GREEN("Зеленый");

    final String label;

    TrafficLight(String label) {
        this.label = label;
    }
}

void main(){
    for(int i=1; i<100; i++) {
        TrafficLight[] all = TrafficLight.values();
        TrafficLight light = all[new Random().nextInt(all.length)];
        switch (light) {
            case GREEN -> System.out.println("go");
            case RED -> System.out.println("wait");
             case YELLOW -> System.out.println("ready");
        }
    }
}
