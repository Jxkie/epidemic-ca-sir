package org.example.model;

public class Person {

    private CellState state;
    private int immuneLeft;
    public Person(CellState state) {
        this.state = state;
        this.immuneLeft = 0;
    }

    public CellState getState() {
        return state;
    }

    public int getImmuneLeft() {
        return immuneLeft;
    }

    public void setSusceptible() {
        state = CellState.SUSCEPTIBLE;
        immuneLeft = 0;
    }

    public void setInfected() {
        state = CellState.INFECTED;
        immuneLeft = 0;
    }

    public void setRecovered(int T) {
        state = CellState.RECOVERED;
        immuneLeft = T;
    }

    public void tickImmunity() {
        if (state == CellState.RECOVERED && immuneLeft > 0) {
            immuneLeft--;
        }
    }
}
