import java.awt.*;
import java.util.Random;

public class Tablero {
    public Casilla[][] tablero;
    public String separador = "";

    public Tablero(int dimension){
        inicializar(dimension);
    }

    private void inicializar(int d){
        this.tablero = null;
        try {
            this.tablero = new Casilla[d][d];
            fill(true, d);
        }catch (NegativeArraySizeException e){
            System.out.println(e.getMessage());
            fill(false, d);
        }
    }

    public void fill(boolean custom, int size){
        if(custom){
            for(int i = 0; i<size; i++){
                for(int j = 0; j<size; j++){
                    this.tablero[i][j] = new Casilla(false);
                }
                separador += "--";
            }
        }else{
            this.tablero = new Casilla[6][6];
            System.out.println("Valor incorrecto, se procedera a generar un grid de 6x6");
            for(int i = 0; i<6; i++){
                for(int j = 0; j<6; j++){
                    this.tablero[i][j] = new Casilla(false);
                }
                separador += "--";
            }
        }
    }

    public void mainLoop(){
        for(int i = 0; i<this.tablero.length; i++){
            String fila = "";
            for(int j=0; j<this.tablero.length; j++){
                fila = addCharLinea(fila, i, j);
                int cantidadVecinos = contarVecinosVivos(i, j);
                Casilla casilla = this.tablero[i][j];

                if(casilla.viva){
                    if(cantidadVecinos < 2 || cantidadVecinos > 7){
                        casilla.morir();
                    }
                } else {
                    if(cantidadVecinos > 2){
                        casilla.vivir();
                    }else {
                        if(new Random().nextInt(0,10)==0){
                            casilla.vivir();
                        }
                    }
                }
            }
            System.out.println(fila);
        }
        System.out.println(separador);
    }

    public String addCharLinea(String linea, int posX, int posY){
        linea += this.tablero[posX][posY].viva? Casilla.vivo+" " : Casilla.muerto+" ";
        return linea;
    }

    public String vecinosYOrientacion(int posX, int posY){
        String ret = "";
        int largo = this.tablero.length;

        if(posX > 0 && posX < largo-1 && posY > 0 && posY < largo-1){
            ret = "8C";
        }
        else if(posX == 0 && posY == 0){
            ret = "3S-I";
        }
        else if(posX == 0 && posY == largo-1){
            ret = "3S-D";
        }
        else if(posX == largo-1 && posY == 0){
            ret = "3B-I";
        }
        else if(posX == largo-1 && posY == largo-1){
            ret = "3B-D";
        }
        else if(posX == 0){
            ret = "5S";
        }
        else if(posX == largo-1){
            ret = "5B";
        }
        else if(posY == 0){
            ret = "5I";
        }
        else if(posY == largo-1){
            ret = "5D";
        }
        return ret;
    }

    public int contarVecinosVivos(int posX, int posY){
        int count = 0;
        int size = this.tablero.length;

        for(int i = -1; i <= 1; i++){
            for(int j = -1; j <= 1; j++){
                if(!(i == 0 && j == 0)){
                    int newX = posX + i;
                    int newY = posY + j;

                    if(newX >= 0 && newX < size && newY >= 0 && newY < size){
                        if(this.tablero[newX][newY].viva){
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
}