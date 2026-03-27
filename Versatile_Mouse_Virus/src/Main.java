import java.awt.*;
import java.util.*;


public class Main {



    public static void main(String[] args) throws AWTException {

        boolean flag = true;
        Random random = new Random();
        Robot robot = new Robot();

        int [] numb = new int[8];
        numb[0] = 100;
        numb[1] = 200;
        numb[2] = 400;
        numb[4] = 500;
        numb[5] = 350;
        numb[6] = 600;
        numb[7] = 700;

        for(int number : numb) {

            do {

                robot.mouseMove(number, random.nextInt());


            }while (flag);
        }
    }
}