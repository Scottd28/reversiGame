//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Reversi extends Game implements MouseListener {
    public static final int SCREEN_WIDTH = 850;
    public static final int SCREEN_HEIGHT = 875;
    public static final int MARGIN = 25;
    private static Board board = new Board();
    static int counter = 0;

    public Reversi() {
        super("Reversi!", 850, 875);
        this.setFocusable(true);
        this.requestFocus();
    }

    public void paint(Graphics brush) {
        Color lg = new Color(156, 196, 130);
        brush.setColor(lg);
        brush.fillRect(0, 0, this.width, this.height);
        ++counter;
        brush.setColor(Color.white);
        brush.drawString("Counter is " + counter, 20, 20);
        if (board.whiteToPLay) {
            brush.drawString("Player's turn: white", 150, 20);
        } else {
            brush.drawString("Player's turn: black", 150, 20);
        }

        brush.drawString("white: " + board.whitePieces + "\t\tblack :" + board.blackPieces, 300, 20);
        board.drawBoard(brush, 25);
        if (board.gameOver) {
            brush.setColor(new Color(134, 179, 176));
            brush.fillRect(0, 0, this.width, this.height);
            brush.setColor(Color.white);
            brush.drawString("GAME OVER", 400, 400);
            brush.drawString("white: " + board.whitePieces + "\t\tblack :" + board.blackPieces, 375, 20);
            if (board.whitePieces > board.blackPieces) {
                brush.drawString("winner is WHITE", 400, 420);
            } else if (board.whitePieces < board.blackPieces) {
                brush.drawString("winner is BLACK", 400, 420);
            } else {
                brush.drawString("its a tie!", 400, 420);
            }
        }

    }

    public static void main(String[] args) {
        Reversi game = new Reversi();
        game.repaint();
        game.addMouseListener(game);
    }

    public void mouseClicked(MouseEvent e) {
        System.out.println("click");
        board.handleClick(e);
    }

    public void mousePressed(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }
}
