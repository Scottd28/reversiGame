import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.Graphics;
import java.util.ArrayList;

public class Board {
    private final int CELL_SIZE = 100;
    public int blackPieces;
    public int whitePieces;
    public int pieces;
    public boolean gameOver = false;
    public Disk[][] matrix = new Disk[8][8];
    public boolean whiteToPLay = false;
    public Color currentColor;
    private int MARGIN = 25;
    private int matrixColumn;
    private int matrixRow;

    public Board() {
        // col, row
        matrix[3][3] = new Disk(Color.BLACK, new Point(3, 3));
        matrix[4][4] = new Disk(Color.BLACK, new Point(4, 4));
        matrix[4][3] = new Disk(Color.WHITE, new Point(4, 3));
        matrix[3][4] = new Disk(Color.WHITE, new Point(3, 4));
        currentColor = Color.BLACK;
    }


    public void handleClick(MouseEvent e) {
        Point point = new Point(e.getX(), e.getY());
        matrixColumn = (int) ((point.x - MARGIN) / CELL_SIZE);
        matrixRow = (int) ((point.y - MARGIN) / CELL_SIZE);

        ArrayList<Pair<Integer, Integer>> dicrections = new ArrayList<>();
        dicrections.add(new Pair<>(0, 1));
        dicrections.add(new Pair<>(1, 1));
        dicrections.add(new Pair<>(1, 0));
        dicrections.add(new Pair<>(1, -1));
        dicrections.add(new Pair<>(0, -1));
        dicrections.add(new Pair<>(-1, -1));
        dicrections.add(new Pair<>(-1, 0));
        dicrections.add(new Pair<>(-1, 1));

        ArrayList<Disk> disks = new ArrayList<>();
        for (Pair<Integer, Integer> p : dicrections) {
            int dx = p.getFirst();
            int dy = p.getSecond();
            disks.addAll(checkLine(dy, dx, matrixRow, matrixColumn));
        }

        if (!disks.isEmpty()) {
            //create disk and change colors of disks required
            matrix[matrixColumn][matrixRow] = new Disk(currentColor, new Point(matrixColumn, matrixRow));
            for (Disk d : disks) {
                d.setColor(currentColor);
               // d.turn = true;

//                System.out.println();
            }
            if (!whiteToPLay) {
                whiteToPLay = true;
                currentColor = Color.WHITE;
            } else {
                whiteToPLay = false;
                currentColor = Color.BLACK;
            }

        }


    }

    public ArrayList<Disk> checkLine(int delta_row, int delta_col, int r, int c) {
        ArrayList<Disk> disks = new ArrayList<>();
        if (matrix[c][r] != null) { //there's a disk already there
            // disks.clear();
            return disks; // can't play here
        }

        // we move to the next position
        c += delta_col;
        r += delta_row;

        boolean foundMiddle = false;

        while (c < 8 && c >= 0 && r < 8 && r >= 0) { // is it out of bounds

            Disk d = matrix[c][r];
            if (d == null) { // empty
//                System.out.println("hi");
                disks.clear();
            } else if (d.color == currentColor) {
                if (!foundMiddle) {
                    disks.clear();
//                   System.out.println("bye");
                }
                return disks;
            } else { // disk is opponents color
                foundMiddle = true;
                disks.add(d);
//                System.out.println("k");
            }
            c += delta_col;
            r += delta_row;
        }// while
        // walked off board
        return disks;

    }


    public void drawBoard(Graphics brush, int MARGIN) {

        for (int i = 0; i <= 8 * CELL_SIZE; i += CELL_SIZE) {
            brush.drawLine(i + MARGIN, 0 + MARGIN, i + MARGIN, 8 * CELL_SIZE + MARGIN);
            brush.drawLine(MARGIN, i + MARGIN, 8 * CELL_SIZE + MARGIN, i + MARGIN);
        }

        pieces = 0;
        blackPieces = 0;
        whitePieces = 0;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Disk d = matrix[i][j];
                if (d != null) {
                    d.paint(brush);
                    pieces++;
                    if (d.color.equals(Color.BLACK)) {
                        blackPieces++;
                    } else {
                        whitePieces++;
                    }
                }
            }
        }
        // System.out.println("pieces: " + pieces + "\n" + whitePieces + "\n" + blackPieces);

        if (pieces == 64 || playPossible(brush)) {
            gameOver = true;
        }

    }

    public boolean playPossible(Graphics brush) {
        boolean foundMiddle = false;
        ArrayList<Disk> possiblePlays = new ArrayList<Disk>();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Disk d = matrix[c][r];
                if (d != null) { // not empty
                    if (d.color == currentColor) {
                        if (foundMiddle) {
                            possiblePlays.add(d);
                        }
                    } else { // disk is opponents color
                        foundMiddle = true;
                    }

                }
            }
            for (Disk d : possiblePlays) {
                brush.drawOval((int) d.DISK_LOCATION.x * CELL_SIZE + 30, (int) d.DISK_LOCATION.y * CELL_SIZE + 30, 90, 90);
                System.out.println("disks");
            }
            if (possiblePlays.isEmpty()) {
                return false;
            } else {
                return true;
            }


        }
        return false;
    }
}
