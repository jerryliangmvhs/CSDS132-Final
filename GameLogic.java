package Project_Final;

public class GameLogic {
    private final String[] directions = {"north", "south", "west", "east", "southeast", "northwest", "southwest", "northeast"};
    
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

    public boolean hasOverline(int[][] pieces, int row, int col, int targetStreak) {
        for(int i = 0; i < directions.length; i += 2) {
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak + 1){
                return true;
            }
        }
        return false;
    }
    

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
