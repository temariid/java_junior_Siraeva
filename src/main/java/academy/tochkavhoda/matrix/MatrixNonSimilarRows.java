package academy.tochkavhoda.matrix;

import java.util.*;

public class MatrixNonSimilarRows {
    private final int[][] matrix;

    public MatrixNonSimilarRows(int[][] matrix) {
        this.matrix = matrix;
    }

    public Set<int[]> getNonSimilarRows() {
        List<Set<Integer>> rowSets = new ArrayList<>();
        for (int[] row : matrix) {
            Set<Integer> set = new HashSet<>();
            for (int num : row) {
                set.add(num);
            }
            rowSets.add(set);
        }

        Set<Integer> selectedIndices = new HashSet<>();
        for (int i = 0; i < rowSets.size(); i++) {
            boolean similarFound = false;
            for (int j = 0; j < i; j++) {
                if (rowSets.get(i).equals(rowSets.get(j))) {
                    similarFound = true;
                    break;
                }
            }
            if (!similarFound) {
                selectedIndices.add(i);
            }
        }

        Set<int[]> result = new LinkedHashSet<>();
        for (int index : selectedIndices) {
            result.add(matrix[index]);
        }
        return result;
    }
}