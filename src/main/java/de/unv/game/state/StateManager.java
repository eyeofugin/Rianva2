package de.unv.game.state;


public class StateManager {

    public State currentState;

    public StateManager() {
        currentState = new Arena();
        currentState.start();
    }

}
