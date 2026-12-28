package $Expertise.DataStructures.implemented.Graphs;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * rotten Oranges- leetcode -994
 * Topic- multisource DFS to identify nearby clear oranges
 */

class RottenOrangesSolution{

    private int solve(int[][] grid){
        int rows= grid.length;
        int columns= grid[0].length;
        //Step 1 identify fresh count and put rotten oranges in Queue
        int fresh=0;
        int minutes=0;
        Queue<int[]> queue= new ArrayDeque<>();

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {
                if (grid[i][j]==2)
                    queue.offer(new int[]{i,j});
                else if(grid[i][j]==1)
                    fresh+=1;
            }
        }

        int[][] directionsToTravel= {{-1,0},{1,0},{0,-1},{0,1}};

        while (!queue.isEmpty() && fresh>0){
            int size= queue.size();
            for (int i = 0; i < size; i++) {

                int[] current= queue.poll();
                int row= current[0];
                int column= current[1];

                for (int[] direction : directionsToTravel){
                    int newRow= row+direction[0];
                    int newCol= column+direction[1];
                    if (newRow >= 0 && newRow < rows
                            && newCol >= 0 && newCol < columns
                            && grid[newRow][newCol] == 1) {

                        grid[newRow][newCol] = 2;

                        fresh--;

                        queue.offer(
                                new int[]{newRow, newCol}
                        );
                    }
                }
            }
            minutes+=1;
        }

        return fresh==0?minutes:-1;
    }
}
public class RottenOranges {

    static void main() {

    }
}
