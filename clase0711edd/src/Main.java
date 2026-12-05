public class Main {
    public static void main(String[] args)  {
        int[][] array1={
                {1,0,0},
                {0,1,0},
                {0,0,1}
        };
        int [][] array2= new int[3][3];

        //System.out.println(array1[0][0]);

        for (int filas = 0; filas < array1.length; filas++) {//filas
            for (int columnas = 0; columnas < array1[filas].length; columnas++) {
                System.out.print(array1[filas][columnas]);
            }

            System.out.println();
        }

    }
}