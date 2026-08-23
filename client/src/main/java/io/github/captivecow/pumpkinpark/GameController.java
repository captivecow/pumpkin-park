package io.github.captivecow.pumpkinpark;

public class GameController {

    private final GameModel gameModel;

    public GameController(GameModel gameModel){
        this.gameModel = gameModel;
    }

    public void start(){
        gameModel.update();
    }
}
