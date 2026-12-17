class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int count = 0;

        // Your logic here
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    dfs(i, j, grid, visited);
                    count++;
                }
            }
        }

        return count;
    }

    private void dfs(int row, int col, 
                     char[][] grid, boolean[][] visited) {

        // Your base conditions
        if(row < 0 || col <0 || row>=grid.length ||col >= grid[0].length || grid[row][col] == '0' || visited[row][col]){
            return;
        }

        // Mark as visited
        visited[row][col]=true;

        // Explore neighbours
        dfs(row-1, col, grid, visited);
        dfs(row+1, col, grid, visited);
        dfs(row, col-1, grid, visited);
        dfs(row, col+1, grid, visited);

    }
}