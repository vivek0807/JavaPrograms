package $Expertise.DataStructures.implemented.Matrix;

/**
 * <h1>Leetcode- 200</h1>
 * <li>Number of islands</li>
 * <li>Find how many 1s only have horizontally/vertically neighbours as 1</li>
 * <h3>Approach</h3>
 * <li>We follow a DFs approach at every one</li>
 * <li>Once visited we mark every node as Visited</li>
 * <li>Every completed dfs marks the find of one island</li>
 * <li> We start DFS for nex 1 and unvisited node</li>
 */
public class NumberOfIslands {
    static int numsOfIsland(char[][] grid){

        int numOfIslands=0;
        if (grid==null||grid.length==0||grid[0].length==0)
            return 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j]=='1')
                {   dfs(grid,i,j);
                    numOfIslands+=1;
                }
            }
        }

        return numOfIslands;
    }

    static void dfs(char[][] grid,int row, int col){
        if (row<0||col<0||row>=grid.length||col>=grid[0].length||grid[row][col]=='0')
            return;
        grid[row][col]='0';

        dfs(grid,row+1,col);
        dfs(grid,row-1,col);
        dfs(grid,row,col+1);
        dfs(grid,row,col-1);

    }

    static void main() {

    }
}
