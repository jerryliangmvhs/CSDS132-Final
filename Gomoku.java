package Project_Final;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.List;

/**
 * Gomoku class controls the graphical user interface and the user inputs (placing and displaying pieces)
 * @author Jerry Liang
 */
public class Gomoku extends Application {
    //represents the current turn, true is black's turn, and false is white's turn
    private boolean turn = true;
    //the state of the game, initially false because no one has won yet.
    private boolean gameEnded = false;
    //the amount of same color pieces in a straight line needed to win
    private int winRequirement;
    //number of rows there are on the board
    private int boardHeight;
    //number of columns there are on the board
    private int boardWidth;
    //game logic object to allow us to access the methods from there to validate every move
    private final GameLogic gameLogic = new GameLogic();
    //game board of buttons visually displayed on the screen
    private Button[][] displayPieces;
    //internal integer 2D array of the game board storing which tile and which piece occupies it (0 is empty, 1 is black, 2 is white)
    private int[][] internalPieces;
    //game window opened on the desktop
    private Scene scene;
    //layout that holds the board and textbox
    private BorderPane gui;
    //grid layout that holds the display pieces
    private GridPane board;
    //background object representing an empty space (green tile)
    private final Background emptySpace = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)));
    //background object representing a black piece occupying a green tile
    private final Background blackPiece = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)), new BackgroundFill(Color.BLACK, new CornerRadii(20), new Insets(0.5)));
    //background object representing a white piece occupying a green tile
    private final Background whitePiece = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)), new BackgroundFill(Color.WHITE, new CornerRadii(20), new Insets(0.5)));
    //text box displayed at the bottom of the screen to display messages to the user.
    private final TextField gameMessageTextField = new TextField("");

    /**
     * Opens the Gomoku game window, creates the game board and displays it
     * @param primaryStage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     */
    public void start(Stage primaryStage) {
        //obtain the inputs from the command line followed after Java Gomoku
        List<String> inputs = getParameters().getRaw();

        //game configuration depends on how many values are inputted.
        try{
            //if only one value is inputted, that will be the winning requirement.
            //For example, java Gomoku 5 means exactly 5 in a straight line are needed to win
            //the program will check to see if the winning requirement inputted is reasonable.
            if(inputs.size() == 1 && isValidConfiguration(Integer.parseInt(inputs.get(0)),19,19)){
                //set the board size to the default 19 x 19
                setBoardHeight(19);
                setBoardWidth(19);
                //set the win requirement to the first number entered in the command line
                setWinRequirement(Integer.parseInt(inputs.get(0)));
            }
            //if two values are inputted, that will set the size of the game board
            //for example, java Gomoku 10 10 will make a board with 10 rows and 10 columns.
            //the program will check to see if the size entered is not too big and not too small
            else if(inputs.size() == 2 && isValidConfiguration(5,Integer.parseInt(inputs.get(0)),Integer.parseInt(inputs.get(1)))){
                //set the number of rows to the first number entered in the command line
                setBoardHeight(Integer.parseInt(inputs.get(0)));
                //set the number of columns to the second number entered in the command line
                setBoardWidth(Integer.parseInt(inputs.get(1)));
                //set the win requirement to the default 5 in a straight line
                setWinRequirement(5);
            }
            //if three values are inputted, that will set the winning requirement AND the board size
            //for example, java Gomoku 6 13 13 will make a board of 13 rows and 13 columns and exactly 6 pieces in a straight line are needed to win.
            //the program will check to ensure the board size and winning requirement don't conflict with each other.
            else if(inputs.size() == 3 && isValidConfiguration(Integer.parseInt(inputs.get(0)),Integer.parseInt(inputs.get(1)), Integer.parseInt(inputs.get(2)))){
                //set the win requirement to the first number entered in the command line
                setWinRequirement(Integer.parseInt(inputs.get(0)));
                //set the number of rows to the second number entered in the command line
                setBoardHeight(Integer.parseInt(inputs.get(1)));
                //set the number of columns to the third number entered in the command line.
                setBoardWidth(Integer.parseInt(inputs.get(2)));
            }
            //if the user gives no inputs (e.g. Java Gomoku) or provides an unrealistic input (e.g. Java Gomoku 1000 10 10), the game will start in its default settings
            //the default settings will be a 19 x 19 board and 5 in a straight line are needed to win.
            else{
                //print out message in the console
                System.out.println("No input or unrealistic input. Starting game using default game rules...");
                //start the game using the default configuration of a 19 x 19 board, and 5 in a straight line are needed to win.
                setBoardHeight(19);
                setBoardWidth(19);
                setWinRequirement(5);
            }

        //if the user inputs are not numbers (e.g. Java Gomoku hello world), the program will catch the error.
        //the game will tell the users in the console that the inputs are invalid, and then the game will start in its default settings.
        } catch (NumberFormatException e){
            System.out.println("Invalid parameters entered. Starting game using default game rules...");
            //start the game using the default configuration of a 19 x 19 board, and 5 in a straight line are needed to win.
            setBoardHeight(19);
            setBoardWidth(19);
            setWinRequirement(5);
        }

        displayPieces = new Button[getBoardHeight()][getBoardWidth()];
        internalPieces = new int[getBoardHeight()][getBoardWidth()];
        gui = new BorderPane();
        board = new GridPane();
        gameMessageTextField.setEditable(false);

        for(int row = 0; row < displayPieces.length; row++) {
            for(int col = 0; col < displayPieces[row].length; col++) {
                internalPieces[row][col] = 0;
                displayPieces[row][col] = new Button();
                displayPieces[row][col].setMinSize(10,10);
                displayPieces[row][col].setPrefSize(30,30);
                displayPieces[row][col].setMaxSize(50,50);
                displayPieces[row][col].setBackground(emptySpace);
                displayPieces[row][col].setOnAction(new GameMove(row,col));
                board.add(displayPieces[row][col],col+1,row+1);
            }
        }

        gui.setCenter(board);
        gui.setBottom(gameMessageTextField);
        scene = new Scene(gui);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Liang Jerry Gomoku Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Prompts the application to launch and open the Graphical User Interface (calling start)
     * @param args command line input to customize the game configuration: board size and/or amount to win.
     */
    public static void main(String[] args) {
        Application.launch(args);
    }

    /**
     * Checks if the user set game configuration from the command line input is reasonable or not (e.g. the game board should be bigger than the amount needed to win)
     * @param winRequirement amount needed in a straight line to win
     * @param rows number of rows the board has
     * @param columns number of columns the board has
     * @return true if the board size is not too big (no larger than 25 x 25), the board size is bigger than the amount in a row needed to win, and the amount needed to win is not too small (at least 5 or higher)
     */
    public boolean isValidConfiguration(int winRequirement, int rows, int columns){
        if(rows <= 25 && columns <= 25 && rows >= winRequirement && columns >= winRequirement && winRequirement >= 5){
            return true;
        }
        return false;
    }

    /**
     * Switches the player. If the turn is set to true (it was black's turn), it will set to false (now white's turn), and vice versa.
     */
    public void switchPlayer() {
        if(turn) {
            turn = false;
        }
        else if(!turn) {
            turn = true;
        }
    }

    /**
     * Allow the program to retrieve whose turn it is
     * @return current player's turn: true if it's black's turn and false if it's white's turn
     */
    public boolean getTurn() {
       return turn;
    }

    /**
     * Allow the start method to set how many in a straight line are needed to win
     * @param requirement the number of same color stones in a straight line needed to win.
     */
    public void setWinRequirement(int requirement) {
        this.winRequirement = requirement;
    }

    /**
     * Allow the start method to set the board height of the game which dictates how many rows of buttons there are
     * @param boardHeight number of rows there are on the board
     */
    public void setBoardHeight(int boardHeight) {
        this.boardHeight = boardHeight;
    }

    /**
     * Allow the start method to set the board width of the game which dictates how many columns of buttons there are
     * @param boardWidth number of columns there are on the board
     */
    public void setBoardWidth(int boardWidth) {
        this.boardWidth = boardWidth;
    }

    /**
     * Allow the program to retrieve the board in its current state (including which tiles have a piece and its color)
     * @return game board of clickable buttons
     */
    public Button[][] getDisplayPieces() {
        return displayPieces;
    }

    /**
     * Allow the program to retrieve the numerical form of the board in its current state
     * @return integer 2D array of the current game board state: element with 0 means empty, 1 means has black stone, and 2 means has white stone.
     */
    public int[][] getInternalPieces() {
        return internalPieces;
    }

    /**
     * Allow the program to retrieve the number of same color stones needed in a straight line to win
     * @return number of same color stones in a straight line needed to win
     */
    public int getWinRequirement() {
        return winRequirement;
    }

    /**
     * Allow the program to retrieve the number of rows there are on the board the user previously set
     * @return number of rows the board has
     */
    public int getBoardHeight() {
        return boardHeight;
    }

    /**
     * Allow the program to retrieve the number of columns there are on the board the user previously set
     * @return number of columns the board has
     */
    public int getBoardWidth() {
        return boardWidth;
    }

    /**
     * Allow the program to retrieve the status of the game for whether it has ended or not
     * @return true if the game has ended (someone won) or false otherwise
     */
    public boolean getGameEnded() {
        return gameEnded;
    }

    /**
     * Updates the status of the game when another part of the program has determined if someone has won.
     * @param gameEnded true if someone has won
     */
    public void setGameEnded(boolean gameEnded) {
        this.gameEnded = gameEnded;
    }

    /**
     * Retrieve the text box at the bottom of the screen that the program can use to display text
     * @return the text field object displayed at the bottom of the game
     */
    public TextField getGameMessageTextField() {
        return gameMessageTextField;
    }

    /**
     * Displays the winner at the bottom of the screen if someone has won
     * @param turn true if black won and false if white has won. If no one won, this method is not called (another if-statement checks it)
     */
    public void displayWinner (boolean turn) {
        if(turn) {
            getGameMessageTextField().setText("White won! Game Over.");
        }
        else{
            getGameMessageTextField().setText("Black won! Game over.");
        }
    }

    /**
     * Checks to see if two tiles have matching backgrounds are not (if they have the same piece)
     * @param piece1 first button to compare to
     * @param piece2 second button to compare to
     * @return true if the button have matching backgrounds and false otherwise
     */
    public boolean matchingBackgrounds (Button piece1, Button piece2) {
        return piece1.getBackground().equals(piece2.getBackground());
    }

    /**
     * GameMove nested class handles all the clicks (user inputs) on the game and serves as a bridge between the GUI and the GameLogic class.
     * Communicates with the Game Logic class to validate the player's move and updates the game board after.
     */
    private class GameMove implements EventHandler<ActionEvent> {
        private int buttonRow;
        private int buttonCol;
        private boolean previousTurn;

        /**
         * Event handler constructor with the button's row and column which can be used to easily update the game board
         * @param buttonRow row number of the button clicked
         * @param buttonCol column number of the button clicked
         */
        public GameMove(int buttonRow, int buttonCol) {
            this.buttonRow = buttonRow;
            this.buttonCol = buttonCol;
            previousTurn = Gomoku.this.getTurn();
        }

        /**
         * Allows the program to detect a click on the board and update the integer 2D array version of the board.
         * Then, the board on the screen will only update if the move is valid, otherwise the integer array version of the board will revert.
         * @param e the event which occurred
         */
        public void handle(ActionEvent e) {
            previousTurn = Gomoku.this.getTurn();
            Button buttonClicked = (Button)e.getSource();
            int[][] internalPieces = Gomoku.this.getInternalPieces();

            if(buttonClicked.getBackground().equals(emptySpace) && !getGameEnded()){
                if(!Gomoku.this.getTurn()){
                    internalPieces[buttonRow][buttonCol] = 1;
                }
                else if(Gomoku.this.getTurn()){
                    internalPieces[buttonRow][buttonCol] = 2;
                }
            }
            if(isValidMove()){
                if(internalPieces[buttonRow][buttonCol] == 1){
                    buttonClicked.setBackground(blackPiece);
                }
                else if(internalPieces[buttonRow][buttonCol] == 2){
                    buttonClicked.setBackground(whitePiece);
                }
                Gomoku.this.switchPlayer();
            }

        }

        /**
         * Communicates with the Game Logic class using the integer array version of the board to check if there is a win, a four-four, a three-three, or a normal valid move.
         * @return true if the move does not break any rules or false otherwise.
         */
        public boolean isValidMove(){
            if(gameLogic.hasThreeThree(getInternalPieces(), buttonRow, buttonCol, getWinRequirement()) && !getGameEnded()){
                getGameMessageTextField().setText("A Three Three has been detected. Your piece has been removed; put your piece somewhere else.");
                internalPieces[buttonRow][buttonCol] = 0;
                return false;
            }
            else if(gameLogic.hasFourFour(getInternalPieces(), buttonRow, buttonCol, getWinRequirement()) && !getGameEnded()){
                getGameMessageTextField().setText("A Four Four has been detected. Your piece has been removed; put your piece somewhere else.");
                internalPieces[buttonRow][buttonCol] = 0;
                return false;
            }
            else if(gameLogic.hasExactConsecutiveTiles(getInternalPieces(), buttonRow, buttonCol, getWinRequirement()) && !getGameEnded()){
                setGameEnded(true);
                displayWinner(previousTurn);
                return true;
            }
            else if(!getGameEnded()){
                getGameMessageTextField().setText("");
            }
            return true;
        }
    }

}
