package org.example.neighborhood;

import java.util.ArrayList;
import java.util.List;

public class MooreNeighborhood implements Neighborhood {

    @Override
    public List<int[]> neighbors(int r, int c) {
        List<int[]> res = new ArrayList<>(8);
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                res.add(new int[]{r + dr, c + dc});
            }
        }
        return res;
    }

    @Override
    public String name() {
        return "Moore";
    }
}
