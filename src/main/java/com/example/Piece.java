package com.example;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.imageio.ImageIO;

//you will need to implement two functions in this file.
public class Piece {
    private final boolean color;
    private BufferedImage img;
    
    public Piece(boolean isWhite, String img_file) {
        this.color = isWhite;
         
        try {
            if (this.img == null) {
                this.img = ImageIO.read(new File(System.getProperty("user.dir")+img_file));
            }
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    
    }
    
    
    public boolean getColor() {
        return color;
    }
    
    public Image getImage() {
        return img;
    }
    
    public void draw(Graphics g, Square currentSquare) {
        int x = currentSquare.getX();
        int y = currentSquare.getY();
        
        g.drawImage(this.img, x, y, null);
    }
    
    
    // TO BE IMPLEMENTED!
    //return a list of every square that is "controlled" by this piece. A square is controlled
    //if the piece capture into it legally.
    public ArrayList<Square> getControlledSquares(Square[][] board, Square start) {

        return null;
    }
    

    //TO BE IMPLEMENTED!
    //implement the move function here
    //it's up to you how the piece moves, but at the very least the rules should be logical and it should never move off the board!
    //returns an arraylist of squares which are legal to move to
    //please note that your piece must have some sort of logic. Just being able to move to every square on the board is not
    //going to score any points.
    
    // start.getRow(), start.getCol()

    // lista de los cuadrados a los que te puedes ir con la ficha:
    // diagonal: si esta en un cuadrado blanco, solo sepuede mover por las blancas. Lo mismo con los negros
    // (abajo derecha) sumas 1 tanto al index de la columna como la row. 
    // (abajo izquierda) col -1, row + 1
    // (arriba derecha) col +1, row - 1

    // (arriba izquierda) col -1, row -1
    // (recto: veritcal) si la columna es even o no. (horizontal) si la row es even o no.
    public ArrayList<Square> getLegalMoves(Board b, Square start){

        ArrayList<Square> moves = new ArrayList<>();

            //try to go up
            int row = start.getRow();
            while(row >=0 ){
                if(!b.getSquareArray()[row][start.getCol()].isOccupied()){
                    Square up1 = b.getSquareArray()[row][start.getCol()];
                    moves.add(b.getSquareArray()[row][start.getCol()]);
                }
                else{
                    if(b.getSquareArray()[row][start.getCol()].getOccupyingPiece().getColor()!= color){
                        moves.add(b.getSquareArray()[row][start.getCol()]);
                    }
                    break;
                }
                row--;
            }
            /* 
            for(int col = start.getCol(); col < 8; col++){
                for(int row = start.getRow(); row < 8; row++) {
                      if((start.getCol() < 7) && (start.getRow() < 7))  {
                Square right = b.getSquareArray()[start.getRow()][col];
                Square left = b.getSquareArray()[start.getRow()][-col];
                Square down = b.getSquareArray()[row][start.getCol()];

                moves.add(right);
                moves.add(down);
                moves.add(left);
                }
            }
            */
            
            //if(right.getOccupyingPiece().getColor() != color) {      // solo para saber si la ficha de esa casilla es de tu equipo
           
            
        
        return moves;
    }

}