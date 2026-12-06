package Project_Final;

/**
 * Game Logic class stores many helper method to check if a player has won, made an illegal move, and performs calculations to compute how many same color stones are in a straight line
 * @author Jerry Liang
 */
public class GameLogic {
    /* Array of directions to search. Each direction next to each other in pairs are direct opposites (e.g. north and south are together, and west and east are together)*/
    private final String[] directions = {"north", "south", "west", "east", "southeast", "northwest", "southwest", "northeast"};


    /**
     * Checks if the user set game configuration from the command line input is reasonable or not (e.g. the game board should be bigger than the amount needed to win)
     * @param winRequirement amount needed in a straight line to win
     * @param rows number of rows the board has
     * @param columns number of columns the board has
     * @return true if the board size is not too big (no larger than 25 x 25), the board size is bigger than the amount in a row needed to win, and the amount needed to win is not too small (at least 5 or higher)
     */
    public boolean isValidConfiguration(int winRequirement, int rows, int columns){
        //the setup is considered reasonable if the size is at least 5x5 and less than 25x25
        //additionally, the winning requirement is at least 5 in a straight line but less than the shorter side of the board.
        if(rows <= 25 && columns <= 25 && rows >= winRequirement && columns >= winRequirement && winRequirement >= 5){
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
        //make a counter of how many same color pieces are in a straight line in a given direction, starting from the position of the piece the player played.
        int numberInLine = 0;
        //stores the numerical value of the piece the player played. 1 is black and 2 is white. This is to ensure the pieces scanned in a direction match the newly played piece.
        int referencePiece = pieces[row][col];

        //[row][col] origin point (0,0) is on the top left. Increasing columns go right and Increasing rows go down.
        //since a direction is specified, only one of the directions below will be checked.

        //if the input direction is west, search left
        if(direction.equals("west")){
            //to search left, the column pointer needs to decrease while the row searched is held constant.
            //the search continues until the next tile in the direction is the opposite value or empty, or until we reach the end of the board
            for(int colPointer = col; colPointer >= 0 && referencePiece == pieces[row][colPointer]; colPointer--){
                //increase the counter if the piece matches the played piece.
                numberInLine++;
            }
        }

        //if the input direction is southwest, search diagonally left and down.
        else if(direction.equals("southwest")){
            //set a row and column pointer to mark where to start searching (the position of the newly played piece)
            int rowPointer = row;
            int colPointer = col;
            //to search left and down, the columns pointer decreases, while the row counter pointer goes up
            //the search continues until the next tile in the direction is the opposite value or empty, or until we reach the end of the board
            while(rowPointer < pieces.length && colPointer >= 0 && referencePiece == pieces[rowPointer][colPointer]){
                //if there is a matching piece in the direction and we haven't reached the end of the board yet, advance to the next tile.
                numberInLine++;
                rowPointer++;
                colPointer--;
            }
        }

        //if the input direction is south, search straight down
        else if(direction.equals("south")){
            //to search down, the row pointer goes up while the column counter is held constant.
            //the search continues as long as the piece in the given direction matches and the end of the board is not reached yet.
            for(int rowPointer = row; rowPointer < pieces.length && referencePiece == pieces[rowPointer][col]; rowPointer++){
                //if the piece in the current tile being searched matches the piece played, increase the counter.
                numberInLine++;
            }
        }

        //if the input direction is southeast, search diagonally down and right.
        else if(direction.equals("southeast")){
            //set a row and column pointer to mark where to start searching (the position of the newly played piece)
            int rowPointer = row;
            int colPointer = col;
            //to search diagonally down and right, both the row and column pointer will increase.
            //the search continues as long as the piece matches the newly played piece and if the end of the board has not been reached yet.
            while(rowPointer < pieces.length && colPointer < pieces[row].length && referencePiece == pieces[rowPointer][colPointer]){
                //if the piece matches and the end of the board has not been reached, increase the counter and advance to the next piece.
                numberInLine++;
                rowPointer++;
                colPointer++;
            }
        }

        //if the input direction is east, search directly to the right of the played piece.
        else if(direction.equals("east")){
            //to search right, the columns pointer increases while the row pointer stays constant.
            //the search continues as long as the currently searched tile has the matching piece and the loop has not reached the end of the board yet.
            for(int colPointer = col; colPointer < pieces[row].length && referencePiece == pieces[row][colPointer]; colPointer++){
                //if the piece matches and the counter is not out of bounds, increase the counter.
                numberInLine++;
            }
        }

        //if the input direction is northeast, search diagonally up and right.
        else if(direction.equals("northeast")){
            //set a row and column pointer to mark where to start searching (the position of the newly played piece)
            int rowPointer = row;
            int colPointer = col;
            //to search diagonally up and right, the row pointer goes down (row number is lower the higher up the screen you go) while the column pointer goes up
            //the search continues as long as the piece matches the newly played piece and if the end of the board has not been reached yet.
            while(rowPointer >= 0 && colPointer < pieces[row].length && referencePiece == pieces[rowPointer][colPointer]){
                //if the piece matches and the end of the board has not been reached yet, increase the counter and advance to the next tile.
                numberInLine++;
                rowPointer--;
                colPointer++;
            }
        }

        //if the input direction is north, search straight up
        else if(direction.equals("north")){
            //the row pointer goes down while the column pointer is held constant (row number is lower the further up the screen)
            //the search continues as long as the currently searched tile has the matching piece and the loop has not reached the end of the board yet.
            for(int rowPointer = row; rowPointer >= 0 && referencePiece == pieces[rowPointer][col]; rowPointer--){
                //if the piece matches the newly played piece and the end of the board has not been reached yet, increase the counter.
                numberInLine++;
            }
        }

        //if the input direction is north west, search diagonally up and left.
        else if(direction.equals("northwest")){
            //set a row and column pointer to mark where to start searching (the position of the newly played piece)
            int rowPointer = row;
            int colPointer = col;
            //to search diagonally up and left, both the row and column pointer goes down.
            //the search continues as long as the currently searched tile has the matching piece and the loop has not reached the end of the board yet.
            while(rowPointer >= 0 && colPointer >= 0 && referencePiece == pieces[rowPointer][colPointer]){
                //if the piece matches and the end of the board has not been reached yet, increase the counter and advance to the next tile.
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
        //stores the numerical value of the piece the player played. 1 is black and 2 is white. This is to ensure the pieces scanned in a direction match the newly played piece.
        int referencePiece = pieces[row][col];

        //if the input direction is north, search straight up
        if(direction.equals("north")){
            //to search straight up, the row pointer gets decreased starting from the row of the piece played.
            int rowPointer = row;
            //keep searching straight upwards until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(rowPointer > 0 && pieces[rowPointer][col] == referencePiece){
                //advance to the tile above
                rowPointer--;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[rowPointer][col] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because it's at the boundary or the piece is different.
            return false;
        }

        //if the input direction is south, search straight down
        else if(direction.equals("south")){
            //to search straight down, the row pointer gets increased starting from the row of the piece played.
            int rowPointer = row;
            //keep searching straight downwards until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(rowPointer < pieces.length - 1 && pieces[rowPointer][col] == referencePiece){
                //advance to the tile below
                rowPointer ++;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[rowPointer][col] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        //if the input direction is east, search directly right
        else if(direction.equals("east")){
            //to search directly right, the column pointer gets increased starting from the column of the piece played.
            int colPointer = col;
            //keep searching right until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(colPointer < pieces[row].length - 1 && pieces[row][colPointer] == referencePiece){
                //advance to the tile to the right
                colPointer ++;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[row][colPointer] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        //if the input direction is west, search directly left
        else if(direction.equals("west")){
            //to search directly left, the column pointer gets decreased starting from the column of the piece played.
            int colPointer = col;
            //keep searching left until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(colPointer > 0 && pieces[row][colPointer] == referencePiece){
                //advance to the tile to the left
                colPointer --;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[row][colPointer] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        //if the input direction is northwest, search diagonally up and left
        else if(direction.equals("northwest")){
            //to search diagonally up and left, the row and column pointer decrease starting from the row & column the piece was placed.
            int rowPointer = row;
            int colPointer = col;
            //keep searching left until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(rowPointer > 0 && colPointer > 0 && pieces[rowPointer][colPointer] == referencePiece){
                //advance to the tile diagonally up and left
                rowPointer--;
                colPointer--;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        //if the input direction is northeast, search diagonally up and right
        else if(direction.equals("northeast")){
            //to search diagonally up and right, the row pointer decreases while the column pointer increases, starting from the row & column the piece was placed.
            int rowPointer = row;
            int colPointer = col;
            //keep searching diagonally up and right until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(rowPointer > 0 && colPointer < pieces[rowPointer].length - 1 && pieces[rowPointer][colPointer] == referencePiece){
                //advance to the tile diagonally up and right
                rowPointer--;
                colPointer++;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        //if the input direction is southwest, search diagonally down and left
        else if(direction.equals("southwest")){
            //to search diagonally down and left, the row pointer increases while the column pointer decreases, starting from the row & column the piece was played.
            int rowPointer = row;
            int colPointer = col;
            //keep searching diagonally down and left until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(rowPointer < pieces.length - 1  && colPointer > 0 && pieces[rowPointer][colPointer] == referencePiece){
                //advance to the tile diagonally down and left
                rowPointer ++;
                colPointer --;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        //if the input direction is southeast, search diagonally down and right.
        else if(direction.equals("southeast")){
            //to search diagonally down and right, the row and column pointer increases, starting from the row & column of the piece played.
            int rowPointer = row;
            int colPointer = col;
            //keep searching diagonally down and right until the tile has the opposite piece, is empty, or the end of the board is reached.
            while(rowPointer < pieces.length - 1 && colPointer < pieces[rowPointer].length - 1 && pieces[rowPointer][colPointer] == referencePiece){
                //advance to the tile diagonally down and right
                rowPointer ++;
                colPointer ++;
            }
            //if the tile stopped at is empty, this means the group in the given direction is open.
            if(pieces[rowPointer][colPointer] == 0){
                return true;
            }
            //otherwise, the group is not open in the given direction either because its end is touching the boundary or is touching a different piece.
            return false;
        }

        return false;
    }

    /**
     * Checks to see if a player has won (placed a piece that yields the exact winning amount of same color stones in a straight line)
     * @param pieces the integer 2D array version of the game board. 0 being an empty tile, 1 being a black stone is there, and 2 being a white stone is there
     * @param row the row of the game board the user clicked on
     * @param col the column of the game board the user clicked on
     * @param targetStreak the amount of same color stones in a straight line required to win.
     * @return true if there are exactly the winning amount of same color stones in a straight line and false otherwise
     */
    public boolean hasExactConsecutiveTiles(int[][] pieces, int row, int col, int targetStreak) {
        //cycle through the array of directions.
        //Since the array of directions have direct opposite directions next to each other, we can run them in pairs and increment the loop by two.
        for(int i = 0; i < directions.length; i += 2) {
            //add up the number of same color stones in a straight line from the two direct opposite directions and subtract one (the starting piece is double counted)
            //if the number of same color stones in a straight line are equal to the amount in a straight line needed to win
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak){
                //check to see if there is an overline (the move doesn't exceed the amount in a straight line needed to win)
                if(!hasOverline(pieces,row,col,targetStreak)){
                    //if the move didn't result in an overline, conclude the player got the winning requirement in a straight line.
                    return true;
                }

            }
        }
        //otherwise, conclude the move did not reach the winning requirement need in a straight line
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
        //cycle through the array of directions.
        //Since the array of directions have direct opposite directions next to each other, we can run them in pairs and increment the loop by two.
        for(int i = 0; i < directions.length; i += 2) {
            //add up the number of same color stones in a straight line from the two direct opposite directions and subtract one (the starting piece is double counted)
            //if the number of same color stones in a straight line exceeds the amount in a straight line needed to win
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 >= targetStreak + 1){
                //conclude the move played is an overline
                return true;
            }
        }
        //otherwise, conclude that the piece played did not result in exceeding the amount in a straight line needed to win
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
        //keep track of how many groups of one less than the amount needed to win in a straight line are created (four by default) from the piece the player played.
        int numberOfFours = 0;
        //cycle through the array of directions.
        //Since the array of directions have direct opposite directions next to each other, we can run them in pairs and increment the loop by two.
        for(int i = 0; i < directions.length; i += 2) {
            //add up the number of same color stones in a straight line from the two direct opposite directions and subtract one (the starting piece is double counted)
            //if the number of same color stones in a straight line are equal to one less than the winning amount, increase the counter.
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak - 1){
                numberOfFours ++;
            }
        }
        //if there are more than two groups of one less needed to win, in a straight line, conclude the move played is a "four-four".
        if(numberOfFours >= 2){
            return true;
        }
        //otherwise, this move played is not a "four-four"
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
        //make a counter of how many groups there are of two less than the amount needed to win, matching colors in a straight line
        int numberOfOpenThrees = 0;
        //cycle through the array of directions.
        //Since the array of directions have direct opposite directions next to each other, we can run them in pairs and increment the loop by two.
        for(int i = 0; i < directions.length; i += 2) {
            //add up the number of same color stones in a straight line from the two direct opposite directions and subtract one (the starting piece is double counted)
            //if the number of same color stones in a straight line are equal to two less than the winning amount, check to see if both ends of that group are empty.
            if(numberInLine(pieces,row,col,directions[i]) + numberInLine(pieces,row,col,directions[i+1]) - 1 == targetStreak - 2){
                //if the end of the group is empty in both directions, increase the counter
                if(isOpen(pieces,row,col,directions[i]) && isOpen(pieces,row,col,directions[i+1])){
                    numberOfOpenThrees ++;
                }
            }
        }
        //if there are more than two groups of two less than the amount needed to win, in a straight line and are open ended, conclude this move is a "three-three"
        if(numberOfOpenThrees >= 2){
            return true;
        }
        //otherwise, this move is not a "three-three"
        return false;
    }
}
