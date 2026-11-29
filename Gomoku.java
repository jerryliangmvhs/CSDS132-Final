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
    private Background emptySpace = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)));
    private Background blackPiece = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)), new BackgroundFill(Color.BLACK, new CornerRadii(20), new Insets(0.5)));
    private Background whitePiece = new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, new Insets(0.5)), new BackgroundFill(Color.WHITE, new CornerRadii(20), new Insets(0.5)));
    private TextField gameMessageTextField = new TextField("");

    public void start(Stage primaryStage) {
        List<String> inputs = getParameters().getRaw();

        try{
            if(inputs.size() == 1 && isValidConfiguration(Integer.parseInt(inputs.get(0)),19,19)){
                setBoardHeight(19);
                setBoardWidth(19);
                setWinRequirement(Integer.parseInt(inputs.get(0)));
            }
            else if(inputs.size() == 2 && isValidConfiguration(Integer.parseInt(inputs.get(0)),Integer.parseInt(inputs.get(1)))){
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

    public static void main(String[] args) {
        Application.launch(args);
    }

    public boolean isValidConfiguration(int rows, int columns){
        if(rows <= 25 && columns <= 25 && rows >= 5 && columns >= 5){
            return true;
        }
        return false;
    }

    public boolean isValidConfiguration(int winRequirement, int rows, int columns){
        if(rows <= 25 && columns <= 25 && rows >= winRequirement && columns >= winRequirement){
            return true;
        }
        return false;
    }

    public void switchPlayer() {
        if(turn) {
            turn = false;
        }
        else if(!turn) {
            turn = true;
        }
    }

    public boolean getTurn() {
       return turn;
    }

    public void setWinRequirement(int requirement) {
        this.winRequirement = requirement;
    }

    public void setBoardHeight(int boardHeight) {
        this.boardHeight = boardHeight;
    }

    public void setBoardWidth(int boardWidth) {
        this.boardWidth = boardWidth;
    }

    public Button[][] getDisplayPieces() {
        return displayPieces;
    }
    
    public int[][] getInternalPieces() {
        return internalPieces;
    }

    public int getWinRequirement() {
        return winRequirement;
    }

    public int getBoardHeight() {
        return boardHeight;
    }

    public int getBoardWidth() {
        return boardWidth;
    }

    public boolean getGameEnded() {
        return gameEnded;
    }

    public void setGameEnded(boolean gameEnded) {
        this.gameEnded = gameEnded;
    }

    public TextField getGameMessageTextField() {
        return gameMessageTextField;
    }
    

    public void displayWinner (boolean turn) {
        if(turn) {
            getGameMessageTextField().setText("White won! Game Over.");
        }
        else{
            getGameMessageTextField().setText("Black won! Game over.");
        }
    }

    public boolean matchingBackgrounds (Button piece1, Button piece2) {
        return piece1.getBackground().equals(piece2.getBackground());
    }

    private class GameMove implements EventHandler<ActionEvent> {
        private int buttonRow;
        private int buttonCol;
        private boolean previousTurn;


        public GameMove(int buttonRow, int buttonCol) {
            this.buttonRow = buttonRow;
            this.buttonCol = buttonCol;
            previousTurn = Gomoku.this.getTurn();
        }

        public void handle(ActionEvent e) {
            previousTurn = Gomoku.this.getTurn();
            Button buttonClicked = (Button)e.getSource();
            System.out.println("Row: " + buttonRow + "Col: " + buttonCol);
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
