/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.eljocdelpenjat;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author ferdaousse
 */
public class ElJocDelPenjat {

    static final Scanner sc = new Scanner(System.in);

    static String[] PARAULES = {
            "hola", "cadira", "tisores", "riu", "fotografia", "escala",
            "llibre", "ordinador", "ratoli", "armari", "pati", "programa", "columna"
    };

    static String[] DIBUIXOS = {
            """
                       +---+
                           |
                           |
                           |
                          ===
                    """,
            """
                       +---+
                       O   |
                           |
                           |
                          ===
                    """,
            """
                       +---+
                       O   |
                       |   |
                           |
                          ===
                    """,
            """
                       +---+
                       O   |
                      /|   |
                           |
                          ===
                    """,
            """
                       +---+
                       O   |
                      /|\\  |
                           |
                          ===
                    """,
            """
                       +---+
                       O   |
                      /|\\  |
                      /    |
                          ===
                    """,
            """
                       +---+
                       O   |
                      /|\\  |
                      / \\  |
                          ===
                    """
    };

    public static String obtenirParaula() {
        Random r = new Random();
        return PARAULES[r.nextInt(PARAULES.length)];
    }

    public static void mostrarNinot(int errors) {
        if (errors >= 0 && errors < DIBUIXOS.length) {
            System.out.println(DIBUIXOS[errors]);
        }
    }

    public static char demanarLletra() {
        char lletra = ' ';
        while (true){
            System.out.print("Entra una lletra: ");
            if (sc.hasNextLine()) {
                String input = sc.nextLine().toLowerCase();
                if (input.length() == 1 && input.charAt(0) >= 'a' && input.charAt(0) <= 'z') {
                    lletra = input.charAt(0);
                    break;
                }
            }else {
                break;
            }
            System.out.println("Lletra no vàlida, torna-ho a intentar.");
        }
        return lletra;
    }

    public static char[] inicialitzarEstat(String paraula) {
        char[] estat = new char[paraula.length()];
        Arrays.fill(estat, '_');
        return estat;
    }

    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra) {
        boolean trobat = false;
        for (int i = 0; i < paraula.length(); i++) {
            if (paraula.charAt(i) == lletra) {
                estat[i] = lletra;
                trobat = true;
            }
        }
        return trobat;
    }

    public static void mostrarEstat(char[] estat) {
        for (char c : estat) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public static boolean paraulaCompletada(char[] estat) {
        for (char c : estat) {
            if (c == '_')
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String paraula = obtenirParaula();
        char[] estat = inicialitzarEstat(paraula);
        int errors = 0;

        while (errors < 6 && !paraulaCompletada(estat)) {
            System.out.println("PARAULA:");
            mostrarEstat(estat);
            System.out.println("Errors: " + errors + "/6");
            mostrarNinot(errors);

            char lletra = demanarLletra();

            if (actualitzarEstat(estat, paraula, lletra)) {
                System.out.println("Molt bé! La  lletra '" + lletra + "' hi és!");
            } else {
                System.out.println("La lletra '" + lletra + "' no hi és.");
                errors++;
            }
        }

        if (paraulaCompletada(estat)) {
            System.out.println("HAS GUANYAT! La paraula era: " + paraula);
        } else
            mostrarNinot(6);
        System.out.println("HAS PERDUT! La paraula era: " + paraula);
    }
}
