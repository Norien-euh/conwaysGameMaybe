import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Escribe que tan grande debe ser el mundo");
        int wh = new Scanner(System.in).nextInt();

        Tablero t = new Tablero(wh);

        boolean playing = true;
        while (playing){
            t.mainLoop();
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
