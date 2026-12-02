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

    private boolean turn = true;
    private boolean gameEnded = false;
    private int winRequirement;
    private int boardHeight;
    private int boardWidth;
    private final GameLogic gameLogic = new GameLogic();
    private Button[][] displayPieces;
    private int[][] internalPieces;
    private Scene scene;
    private BorderPane gui;
    private GridPane board;
    private final Background emptySpace = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)));
    private final Background blackPiece = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)), new BackgroundFill(Color.BLACK, new CornerRadii(20), new Insets(0.5)));
    private final Background whitePiece = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)), new BackgroundFill(Color.WHITE, new CornerRadii(20), new Insets(0.5)));
    private final TextField gameMessageTextField = new TextField("");

    /**
     * Opens the Gomoku game window, creates the game board and displays it
     * @param primaryStage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     */
    public void start(Stage primaryStage) {
        List<String> inputs = getParameters().getRaw();

        try{
            if(inputs.size() == 1 && isValidConfiguration(Integer.parseInt(inputs.get(0)),19,19)){
                setBoardHeight(19);
                setBoardWidth(19);
                setWinRequirement(Integer.parseInt(inputs.get(0)));
            }
            else if(inputs.size() == 2 && isValidConfiguration(5,Integer.parseInt(inputs.get(0)),Integer.parseInt(inputs.get(1)))){
                setBoardHeight(Integer.parseInt(inputs.get(0)));
                setBoardWidth(Integer.parseInt(inputs.get(1)));
                setWinRequirement(5);
            }
            else if(inputs.size() == 3 && isValidConfiguration(Integer.parseInt(inputs.get(0)),Integer.parseInt(inputs.get(1)), Integer.parseInt(inputs.get(2)))){
                setWinRequirement(Integer.parseInt(inputs.get(0)));
                setBoardHeight(Integer.parseInt(inputs.get(1)));
                setBoardWidth(Integer.parseInt(inputs.get(2)));
            }
            else{
                System.out.println("No input or unrealistic input. Starting game using default game rules...");
                setBoardHeight(19);
                setBoardWidth(19);
                setWinRequirement(5);
            }

        } catch (NumberFormatException e){
            System.out.println("Invalid parameters entered. Starting game using default game rules...");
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
