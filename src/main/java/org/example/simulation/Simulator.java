package org.example.simulation;

import org.example.model.CellState;
import org.example.model.Grid;
import org.example.model.Person;
import org.example.neighborhood.Neighborhood;

import java.util.Random;

public class Simulator {

    private Grid grid;
    private final double pr;
    private final double pi;
    private final int T;
    private Neighborhood neighborhood;
    private final Random rnd;
    private int step = 0;

    public Simulator(Grid grid, double pr, double pi, int T, Neighborhood neighborhood, long seed) {
        this.grid = grid;
        this.pr = pr;
        this.pi = pi;
        this.T = T;
        this.neighborhood = neighborhood;
        this.rnd = new Random(seed);
    }

    public Grid getGrid() {
        return grid;
    }

    public Neighborhood getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(Neighborhood n) {
        this.neighborhood = n;
    }

    /**
     * Performs one synchronous simulation step.
     * All infections and recoveries are computed
     * based on the state at the beginning of the step.
     */
    public StepResult tick() {
        Grid next = grid.copy();

        for (int r = 0; r < grid.size(); r++) {
            for (int c = 0; c < grid.size(); c++) {

                Person pOld = grid.get(r, c);

                if (pOld.getState() == CellState.INFECTED) {

                    // Try to infect neighboring susceptible cells
                    for (int[] nb : neighborhood.neighbors(r, c)) {
                        Person qOld = grid.get(nb[0], nb[1]);
                        if (qOld.getState() == CellState.SUSCEPTIBLE) {
                            if (rnd.nextDouble() < pi) {
                                next.get(nb[0], nb[1]).setInfected();
                            }
                        }
                    }

                    // Recover with probability pr
                    if (rnd.nextDouble() < pr) {
                        next.get(r, c).setRecovered(T);
                    }
                }
            }
        }

        // Update immunity timers and count S / I / R
        int s = 0, i = 0, rCount = 0;

        for (int r = 0; r < grid.size(); r++) {
            for (int c = 0; c < grid.size(); c++) {
                Person p = next.get(r, c);

                if (p.getState() == CellState.RECOVERED) {
                    p.tickImmunity();
                    if (p.getImmuneLeft() == 0) {
                        p.setSusceptible();
                    }
                }

                switch (p.getState()) {
                    case SUSCEPTIBLE -> s++;
                    case INFECTED -> i++;
                    case RECOVERED -> rCount++;
                }
            }
        }

        grid = next;
        step++;

        return new StepResult(step, s, i, rCount);
    }

    /**
     * Counts the current number of
     * susceptible, infected and recovered cells
     * without advancing the simulation.
     */
    public StepResult countNow() {
        int s = 0, i = 0, rCount = 0;

        for (int r = 0; r < grid.size(); r++) {
            for (int c = 0; c < grid.size(); c++) {
                switch (grid.get(r, c).getState()) {
                    case SUSCEPTIBLE -> s++;
                    case INFECTED -> i++;
                    case RECOVERED -> rCount++;
                }
            }
        }
        return new StepResult(step, s, i, rCount);
    }
}
