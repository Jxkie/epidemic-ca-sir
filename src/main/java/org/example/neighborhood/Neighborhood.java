package org.example.neighborhood;

import java.util.List;

public interface Neighborhood {
    List<int[]> neighbors(int r, int c);
    String name();
}
