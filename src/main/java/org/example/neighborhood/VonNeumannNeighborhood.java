package org.example.neighborhood;

import java.util.List;

public class VonNeumannNeighborhood implements Neighborhood {

    @Override
    public List<int[]> neighbors(int r, int c) {
        return List.of(
                new int[]{r - 1, c},
                new int[]{r + 1, c},
                new int[]{r, c - 1},
                new int[]{r, c + 1}
        );
    }

    @Override
    public String name() {
        return "Von Neumann";
    }
}
