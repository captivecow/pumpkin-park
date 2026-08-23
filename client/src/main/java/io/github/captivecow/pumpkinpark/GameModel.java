package io.github.captivecow.pumpkinpark;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    private final List<GameObserver> observers = new ArrayList<>();

    public void addObserver(GameObserver gameObserver){
        observers.add(gameObserver);
    }

    public void update(){
        for (GameObserver observer : observers) {
            observer.render();
        }
    }
}
