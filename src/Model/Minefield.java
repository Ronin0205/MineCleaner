package Model;

import java.util.ArrayList;

public class Minefield{

    private ArrayList<ArrayList<Field>> minefield;
    private int rows;
    private int cols;
    private int numberOfMines;

    public Minefield(int height, int width, int numberOfMines){
        this.rows = height;
        this.cols = width;
        this.numberOfMines = numberOfMines;
        for (int i = 0; i < rows; i++){
            ArrayList<Field> row = new ArrayList<>();
            for (int j = 0; j < cols;j++){
                row.add(new Field(false));
            }
            this.minefield.add(row);
        }
    }


    public ArrayList<Field> getNeighbors(int row, int col){
        ArrayList<Field> neighbors = new ArrayList<>();

        int numRows = minefield.size();
        int numCols = minefield.get(0).size();

        int[][] directions = {
                {-1,-1},{-1,0},{-1,+1},
                {0,+1},{+1,+1},{+1,0},
                {+1,-1},{0,-1}
        };

        for (int[] d : directions){
            int newRow = row + d[0];
            int newCol = col + d[1];

            //Checks for grid boundaries
            if (newRow >= 0 && newRow < numRows && newCol >= 0 && newCol < numCols){
                neighbors.add(minefield.get(newRow).get(newCol));
            }
        }
        return neighbors;
    }

    public void initMinefield(){
        for (int i = 0; i < cols; i++){
            for (int y = 0; y < rows; y++){
                this.minefield.get(randomY()).get(randomX()).setMine(true);
            }
        }
    }




    public int checkMinesAround(){

        int numRows = minefield.size();
        int numCols = minefield.get(0).size();


        int mineCount = 0;

        for (int row = 0; row < numRows; row++){
            for (int col = 0; col < numCols; col++){
                Field current = minefield.get(row).get(col);

                if (!current.getMine()){

                    for (Field neighbor : getNeighbors(row,col)){
                        if (neighbor.getMine()){
                            mineCount++;
                        }
                    }

                    current.setNumberOfMinesAround(mineCount);
                }
            }
        }
        return mineCount;
    }



    // Returns true if adjacent field has 0 mines around
    public boolean checkAdjacentField(int x, int y){
        return true;
    }


    private int randomY(){
        return (int)(Math.random() * this.rows);
    }

    private int randomX(){
        return (int)(Math.random() * this.cols);
    }
}
