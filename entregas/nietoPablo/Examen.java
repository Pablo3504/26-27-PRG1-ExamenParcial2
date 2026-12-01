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
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
            System.out.println("Gallinas capturadas: " + capturadas + "/" + gallinas.length);
            System.out.print("W/A/S/D para mover, Q para salir: ");
            orden = leerTecla(scanner);
            if (!orden.equals("q")) {
                int[] posicion = moverCampesino(mundo, filaCampesino, columnaCampesino, orden);
                filaCampesino = posicion[0];
                columnaCampesino = posicion[1];
                if (capturarGallina(gallinas, filaCampesino, columnaCampesino)) {
                    capturadas++;
                }
                if (capturadas < gallinas.length) {
                    moverGallinas(mundo, gallinas, filaCampesino, columnaCampesino);
                }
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
                    if (hayGallina(gallinas, fila, columna)) {
                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[mundo[fila][columna]]);
                    }
                }
            }
            System.out.println();
        }
    }

    static boolean puedeMoverCampesino(int[][] mundo, int fila, int columna) {
        return fila >= 0 && fila < mundo.length
                && columna >= 0 && columna < mundo[fila].length
                && (mundo[fila][columna] == 0 || mundo[fila][columna] == 4);
    }

    static String leerTecla(Scanner scanner) {
        String orden = "q";
        if (scanner.hasNext()) {
            orden = scanner.next().toLowerCase();
        }
        return orden;
    }

    static int[] moverCampesino(int[][] mundo, int fila, int columna, String orden) {
        int nuevaFila = fila;
        int nuevaColumna = columna;
        if (orden.equals("w")) {
            nuevaFila--;
        } else if (orden.equals("s")) {
            nuevaFila++;
        } else if (orden.equals("a")) {
            nuevaColumna--;
        } else if (orden.equals("d")) {
            nuevaColumna++;
        }
        if (puedeMoverCampesino(mundo, nuevaFila, nuevaColumna)) {
            fila = nuevaFila;
            columna = nuevaColumna;
        }
        return new int[] { fila, columna };
    }

    static boolean hayGallina(int[][] gallinas, int fila, int columna) {
        boolean encontrada = false;
        for (int indice = 0; indice < gallinas.length; indice++) {
            if (gallinas[indice][0] == fila && gallinas[indice][1] == columna) {
                encontrada = true;
            }
        }
        return encontrada;
    }

    static boolean casillaOcupada(int[][] gallinas, int fila, int columna,
            int filaCampesino, int columnaCampesino) {
        return (fila == filaCampesino && columna == columnaCampesino)
                || hayGallina(gallinas, fila, columna);
    }

    static boolean puedeMoverGallina(int[][] mundo, int[][] gallinas, int fila, int columna,
            int filaCampesino, int columnaCampesino) {
        return fila >= 0 && fila < mundo.length
                && columna >= 0 && columna < mundo[fila].length
                && mundo[fila][columna] != 1 && mundo[fila][columna] != 2
                && !casillaOcupada(gallinas, fila, columna, filaCampesino, columnaCampesino);
    }

    static void moverGallinas(int[][] mundo, int[][] gallinas, int filaCampesino,
            int columnaCampesino) {
        for (int indice = 0; indice < gallinas.length; indice++) {
            if (gallinas[indice][0] != -1) {
                int nuevaFila = gallinas[indice][0];
                int nuevaColumna = gallinas[indice][1];
                int movimiento = (int) (Math.random() * 5);
                if (movimiento == 1) {
                    nuevaFila--;
                } else if (movimiento == 2) {
                    nuevaFila++;
                } else if (movimiento == 3) {
                    nuevaColumna--;
                } else if (movimiento == 4) {
                    nuevaColumna++;
                }
                if (movimiento != 0 && puedeMoverGallina(mundo, gallinas, nuevaFila,
                        nuevaColumna, filaCampesino, columnaCampesino)) {
                    gallinas[indice][0] = nuevaFila;
                    gallinas[indice][1] = nuevaColumna;
                    if (mundo[nuevaFila][nuevaColumna] == 4) {
                        usarTobogan(mundo, gallinas, indice, filaCampesino, columnaCampesino);
                    }
                }
            }
        }
    }

    static int[] buscarOtraBoca(int[][] mundo, int filaEntrada, int columnaEntrada) {
        int[] salida = { -1, -1 };
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (mundo[fila][columna] == 4
                        && (fila != filaEntrada || columna != columnaEntrada)) {
                    salida[0] = fila;
                    salida[1] = columna;
                }
            }
        }
        return salida;
    }

    static void usarTobogan(int[][] mundo, int[][] gallinas, int indice,
            int filaCampesino, int columnaCampesino) {
        int[] salida = buscarOtraBoca(mundo, gallinas[indice][0], gallinas[indice][1]);
        if (puedeMoverGallina(mundo, gallinas, salida[0], salida[1],
                filaCampesino, columnaCampesino)) {
            gallinas[indice][0] = salida[0];
            gallinas[indice][1] = salida[1];
        }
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
