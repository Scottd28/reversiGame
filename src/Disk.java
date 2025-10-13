import java.awt.*;
import java.util.ArrayList;

public class Disk {
        private static final int  DISK_HEIGHT = 90;
        private static final int  DISK_WIDTH = 90;
        private final int CELL_SIZE = 100;

        public boolean turn = false;

        public Color color;

        public Color oppositeColor;
        public Point DISK_LOCATION;

        public Disk(Color c, Point location){
                color = c;
                DISK_LOCATION = location ;

        }

        public void paint(Graphics brush){
                brush.setColor(color);
                if (color == Color.BLACK){
                        oppositeColor = Color.WHITE;
                } else{
                        oppositeColor = Color.BLACK;
                }


                brush.fillOval((int) DISK_LOCATION.x*CELL_SIZE+30, (int) DISK_LOCATION.y*CELL_SIZE+30, DISK_HEIGHT, DISK_WIDTH);
        }


        public void setColor(Color c) {
             color = c ;
        }


}
