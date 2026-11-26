package Labirinto;

import static Labirinto.CacadorDeTesouros.acharCaminho;

public class Main {
    public static void main(String[] args) {
        // Caso 1: caminho direto
        Labirinto labirinto = new Labirinto(
                "S . . # # #",
                "# # . # # #",
                "# # . . # #",
                "# # # . # #",
                "# # # . . E",
                "# # # # # #");
        acharCaminho(labirinto);
        System.out.println();

        // Caso 2: vários tesouros
        labirinto = new Labirinto(
                "S . . # . .",
                "# # . # . #",
                ". . . . T .",
                ". # # # . #",
                ". . T . . #",
                ". # # # # #",
                "E # # # # #");
        acharCaminho(labirinto);
        System.out.println();

        // Caso 3: sem saída
        labirinto = new Labirinto(
                "S . . # . .",
                "# # . # . #",
                ". . . . T .",
                ". # # # # #",
                ". . T . # E",
                "# # # # # #");
        acharCaminho(labirinto);
    }
}
