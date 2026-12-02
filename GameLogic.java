package Project_Final;

/**
 * Game Logic class stores many helper method to check if a player has won, made an illegal move, and performs calculations to compute how many same color stones are in a straight line
 * @author Jerry Liang
 */
public class GameLogic {
    private final String[] directions = {"north", "south", "west", "east", "southeast", "northwest", "southwest", "northeast"};

    /**
     * Checks to see if a player has won (placed a piece that yields the exact winning amount of same color stones in a straight line)
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param targetStreak the amount of same color stones in a straight line required to win.
     * @return true if there are exactly the winning amount of same color stones in a straight line and false otherwise
     */
    public boolean hasExactConsecutiveTiles(int[][] pieces, int row, int col, int targetStreak) {
        for(int i = 0; i < directions.length; i += 2) {
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak){

                if(!hasOverline(pieces,row,col,targetStreak)){
                    return true;
                }

            }
        }
        return false;
    }

    /**
     * Checks to see if a piece a player played resulted in yielding more than the winning amount of same color stones in a straight line
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param targetStreak the amount of same color stones in a straight line required to win
     * @return true if there are more than the number of required winning amount of same color stones in a straight line
     */
    public boolean hasOverline(int[][] pieces, int row, int col, int targetStreak) {
        for(int i = 0; i < directions.length; i += 2) {
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak + 1){
                return true;
            }
        }
        return false;
    }

    /**
     * Checks to see if a piece a player played results in two or more groups of one less than the amount needed to win in a row (by default this would be two groups of four in a row)
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param targetStreak the amount of same color stones in a straight line required to win
     * @return true if a piece played yields at least two or more groups of one less than the amount to win in a row and false otherwise
     */
    public boolean hasFourFour(int[][] pieces, int row, int col, int targetStreak) {
        int numberOfFours = 0;
        for(int i = 0; i < directions.length; i += 2) {
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak - 1){
                numberOfFours ++;
            }
        }
        if(numberOfFours >= 2){
            return true;
        }
        return false;
    }

    /**
     * Checks to see if a piece a player played results in two or more groups of two less than the amount needed to win, and if both ends of the group are empty (by default this would be two open groups of three in a row)
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param targetStreak the amount of same color stones in a straight line required to win
     * @return true if the piece played results in two or more groups of two less the amount needed to win, where the ends of both groups are empty
     */
    public boolean hasThreeThree(int[][] pieces, int row, int col, int targetStreak) {
        int numberOfOpenThrees = 0;
        for(int i = 0; i < directions.length; i += 2) {
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak - 2){
                if(isOpen(pieces,row,col,directions[i]) && isOpen(pieces,row,col,directions[i+1])){
                    numberOfOpenThrees ++;
                }
            }
        }
        if(numberOfOpenThrees >= 2){
            return true;
        }
        return false;
    }

    /**
     * Computes how many of the same colored piece are in a straight line from and including the piece the player just played.
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param direction which way to search starting from the played piece's position. North, south, east, and west are the top, bottom, right, and left of the screen, respectively.
     * @return the number of same color pieces there are in a straight line from a given direction starting from the placed piece.
     */
    public int numberInLine(int[][] pieces, int row, int col, String direction){
        int numberInLine = 0;
        int referencePiece = pieces[row][col];

        if(direction.equals("west")){
            for(int colPointer = col; colPointer >= 0 && referencePiece == pieces[row][colPointer]; colPointer--){
                numberInLine++;
            }
        }

        else if(direction.equals("southwest")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer < pieces.length && colPointer >= 0 && referencePiece == pieces[rowPointer][colPointer]){
                numberInLine++;
                rowPointer++;
                colPointer--;
            }
        }

        else if(direction.equals("south")){
            for(int rowPointer = row; rowPointer < pieces.length && referencePiece == pieces[rowPointer][col]; rowPointer++){
                numberInLine++;
            }
        }

        else if(direction.equals("southeast")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer < pieces.length && colPointer < pieces[row].length && referencePiece == pieces[rowPointer][colPointer]){
                numberInLine++;
                rowPointer++;
                colPointer++;
            }
        }

        else if(direction.equals("east")){
            for(int colPointer = col; colPointer < pieces[row].length && referencePiece == pieces[row][colPointer]; colPointer++){
                numberInLine++;
            }
        }

        else if(direction.equals("northeast")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer >= 0 && colPointer < pieces[row].length && referencePiece == pieces[rowPointer][colPointer]){
                numberInLine++;
                rowPointer--;
                colPointer++;
            }
        }

        else if(direction.equals("north")){
            for(int rowPointer = row; rowPointer >=0 && referencePiece == pieces[rowPointer][col]; rowPointer--){
                numberInLine++;
            }
        }

        else if(direction.equals("northwest")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer >= 0 && colPointer >= 0 && referencePiece == pieces[rowPointer][colPointer]){
                numberInLine++;
                rowPointer--;
                colPointer--;
            }
        }
        return numberInLine;
    }

    /**
     * Computes if there is an empty space on the end of a straight line of same colored pieces in a given direction.
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param direction which way to search starting from the played piece's position. North, south, east, and west are the top, bottom, right, and left of the screen, respectively.
     * @return true if there is an empty space on the end of a straight line of same colored pieces in the given direction and false otherwise.
     */
    public boolean isOpen(int[][] pieces, int row, int col, String direction){
        int referencePiece = pieces[row][col];
        if(direction.equals("north")){
            int rowPointer = row;
            while(rowPointer > 0 && pieces[rowPointer][col] == referencePiece){
                rowPointer--;
            }

            if(pieces[rowPointer][col] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("south")){
            int rowPointer = row;
            while(rowPointer < pieces.length - 1 && pieces[rowPointer][col] == referencePiece){
                rowPointer ++;
            }

            if(pieces[rowPointer][col] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("east")){
            int colPointer = col;
            while(colPointer < pieces[row].length - 1 && pieces[row][colPointer] == referencePiece){
                colPointer ++;
            }
            if(pieces[row][colPointer] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("west")){
            int colPointer = col;
            while(colPointer > 0 && pieces[row][colPointer] == referencePiece){
                colPointer --;
            }
            if(pieces[row][colPointer] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("northwest")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer > 0 && colPointer > 0 && pieces[rowPointer][colPointer] == referencePiece){
                rowPointer--;
                colPointer--;
            }
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("northeast")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer > 0 && colPointer < pieces[rowPointer].length - 1 && pieces[rowPointer][colPointer] == referencePiece){
                rowPointer--;
                colPointer++;
            }
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("southwest")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer < pieces.length - 1  && colPointer > 0 && pieces[rowPointer][colPointer] == referencePiece){
                rowPointer ++;
                colPointer --;
            }
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            return false;
        }

        else if(direction.equals("southeast")){
            int rowPointer = row;
            int colPointer = col;

            while(rowPointer < pieces.length - 1 && colPointer < pieces[rowPointer].length - 1 && pieces[rowPointer][colPointer] == referencePiece){
                rowPointer ++;
                colPointer ++;
            }
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            return false;
        }

        return false;
    }
}
