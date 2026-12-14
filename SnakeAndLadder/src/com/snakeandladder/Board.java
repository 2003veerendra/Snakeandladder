
package com.snakeandladder;

import java.util.HashMap;
import java.util.Map;

public class Board {

    private Map<Integer, Integer> snakes = new HashMap<>();
    private Map<Integer, Integer> ladders = new HashMap<>();

    public Board() {

        // Snakes: Head -> Tail
        snakes.put(99, 54);
        snakes.put(70, 55);
        snakes.put(52, 42);
        snakes.put(25, 2);
        snakes.put(95, 72);

        // Ladders: Bottom -> Top
        ladders.put(6, 25);
        ladders.put(11, 40);
        ladders.put(60, 85);
        ladders.put(46, 90);
        ladders.put(17, 69);
    }

    public int checkPosition(int position) {

        if (snakes.containsKey(position)) {
            System.out.println("Oops! Snake bite!");
            return snakes.get(position);
        }

        if (ladders.containsKey(position)) {
            System.out.println("Great! You got a ladder!");
            return ladders.get(position);
        }

        return position;
    }
}
