class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Skip forested cells (0) or cells that are part of an already-found group
                if (land[r][c] == 0 || (r > 0 && land[r - 1][c] == 1) || (c > 0 && land[r][c - 1] == 1)) {
                    continue;
                }
                // (r, c) is guaranteed to be the top-left corner of a rectangle
                int r2 = r;
                int c2 = c;
                // Walk down to find the bottom boundary
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }
                // Walk right to find the right boundary
                while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                    c2++;
                }
                result.add(new int[]{r, c, r2, c2});
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}