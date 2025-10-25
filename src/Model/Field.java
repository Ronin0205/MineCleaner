package Model;

public class Field {

    private boolean mine;
    private int numberOfMinesAround;
    private boolean isRevealed;

    public Field(boolean mine){
        this.mine = mine;
        this.numberOfMinesAround = 0;
        this.isRevealed = false;
    }


    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public void setNumberOfMinesAround(int numberOfMinesAround) {
        this.numberOfMinesAround = numberOfMinesAround;
    }

    public boolean getMine(){
        return this.mine;
    }

    public int getNumberOfMinesAround() {
        return numberOfMinesAround;
    }

}
