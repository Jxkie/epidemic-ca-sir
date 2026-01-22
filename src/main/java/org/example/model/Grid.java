package org.example.model;

import java.util.Random;

public class Grid {

    private final int size;
    private final Person[][] cells;

    public Grid(int size) {
        this.size = size;
        this.cells = new Person[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                cells[r][c] = new Person(CellState.SUSCEPTIBLE);
            }
        }
    }

    public int size() {
        return size;
    }

    private int wrap(int x) {
        int m = x % size;
        return m < 0 ? m + size : m;
    }

    public Person get(int r, int c) {
        return cells[wrap(r)][wrap(c)];
    }

    public void infectRandom(Random rnd) {
        int r = rnd.nextInt(size);
        int c = rnd.nextInt(size);
        get(r, c).setInfected();
    }

    public void infectAt(int r, int c) {
        get(r, c).setInfected();
    }

    /** Copy for sync */
    public Grid copy() {
        Grid g = new Grid(size);
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Person p = cells[r][c];
                Person q = g.cells[r][c];

                if (p.getState() == CellState.SUSCEPTIBLE) q.setSusceptible();
                else if (p.getState() == CellState.INFECTED) q.setInfected();
                else q.setRecovered(p.getImmuneLeft());
            }
        }
        return g;
    }
}
