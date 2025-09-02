import java.util.Scanner;

public class main{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = new String[10];
        peliculas[0] = "Dumbo";
        peliculas[1] = "Cenicineta";
        peliculas[2] = "Blanca Nieves";
        peliculas[3] = "El Conjuro";
        peliculas[4] = "El aro";
        peliculas[5] = "Cars";
        peliculas[6] = "Toy Story";
        peliculas[7] = "La Monja";
        peliculas[8] = "El Rey León";
        peliculas[9] = "Frozen";

        int [][] datos;
        int carnet;
        int cantidad;
        int puntuacion;

        System.out.println("Ingrese su número de carnet");
        carnet = entrada.nextInt();

        System.out.println("¿Cuántas personas participarán?");
        cantidad = entrada.nextInt();

        datos = new int [cantidad][10];

        for(int i = 0; i < cantidad; i++){
            System.out.println("Persona: "+ (i+1));

            for(int j = 0; j < 10; j++){
                System.out.println("Ingrese la puntuación para cadapelícula (1-5) " + peliculas[j]);
                puntuacion = entrada.nextInt();

                datos[i][j] = puntuacion;
            }
        }



    }
}