import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        Scanner scanner = new Scanner(System.in);
        String orden = "";
        int capturadas = 0;
        while (!orden.equals("q") && capturadas < gallinas.length) {
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
            System.out.println("Gallinas capturadas: " + capturadas + "/" + gallinas.length);
            System.out.print("W/A/S/D para mover, Q para salir: ");
            if (scanner.hasNext()) {
                orden = scanner.next().toLowerCase();
            } else {
                orden = "q";
            }
            int nuevaFila = filaCampesino;
            int nuevaColumna = columnaCampesino;
            if (orden.equals("w")) {
                nuevaFila--;
            } else if (orden.equals("s")) {
                nuevaFila++;
            } else if (orden.equals("a")) {
                nuevaColumna--;
            } else if (orden.equals("d")) {
                nuevaColumna++;
            }
            if (casillaTransitable(mundo, nuevaFila, nuevaColumna)) {
                filaCampesino = nuevaFila;
                columnaCampesino = nuevaColumna;
            }
            if (!orden.equals("q") && capturarGallina(gallinas, filaCampesino, columnaCampesino)) {
                capturadas++;
            }
        }
        if (capturadas == gallinas.length) {
            System.out.println("Has capturado todas las gallinas.");
        } else {
            System.out.println("Partida terminada. Gallinas capturadas: " + capturadas);
        }
        scanner.close();
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino,
            int columnaCampesino, int[][] gallinas) {
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print(" C ");
                } else {
                    boolean hayGallina = false;
                    for (int indice = 0; indice < gallinas.length; indice++) {
                        if (gallinas[indice][0] == fila && gallinas[indice][1] == columna) {
                            hayGallina = true;
                        }
                    }
                    if (hayGallina) {
                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[mundo[fila][columna]]);
                    }
                }
            }
            System.out.println();
        }
    }

    static boolean casillaTransitable(int[][] mundo, int fila, int columna) {
        return fila >= 0 && fila < mundo.length
                && columna >= 0 && columna < mundo[fila].length
                && (mundo[fila][columna] == 0 || mundo[fila][columna] == 4);
    }

    static boolean capturarGallina(int[][] gallinas, int fila, int columna) {
        boolean capturada = false;
        for (int indice = 0; indice < gallinas.length; indice++) {
            if (gallinas[indice][0] == fila && gallinas[indice][1] == columna) {
                gallinas[indice][0] = -1;
                gallinas[indice][1] = -1;
                capturada = true;
            }
        }
        return capturada;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
