package org.example.ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.example.model.CellState;
import org.example.model.Grid;

public class GridView extends Canvas {

    private final int cellSize;

    public GridView(int size, int cellSize) {
        super(size * cellSize, size * cellSize);
        this.cellSize = cellSize;
    }

    public void draw(Grid grid) {
        GraphicsContext g = getGraphicsContext2D();

        for (int r = 0; r < grid.size(); r++) {
            for (int c = 0; c < grid.size(); c++) {
                CellState st = grid.get(r, c).getState();
                Color color = switch (st) {
                    case SUSCEPTIBLE -> Color.LIGHTGRAY;
                    case INFECTED -> Color.RED;
                    case RECOVERED -> Color.BLUE;
                };

                g.setFill(color);
                g.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
            }
        }
    }
}
