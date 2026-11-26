package Labirinto;

// Guarda o labirinto e acha o menor caminho usando recursão
public class Labirinto {
    char[][] matriz;
    boolean[][] visitado;

    int[][] caminho;      // caminho que está sendo testado
    int tamanho;          // quantas posições tem no caminho atual
    int[][] melhor;       // menor caminho encontrado
    int tamanhoMelhor;

    // Monta a matriz tirando os espaços
    public Labirinto(String... linhas) {
        matriz = new char[linhas.length][];
        for (int i = 0; i < linhas.length; i++) {
            matriz[i] = linhas[i].replace(" ", "").toCharArray();
        }
    }

    // Procura a primeira posição com o símbolo
    public int[] procurar(char simbolo) {
        for (int l = 0; l < matriz.length; l++) {
            for (int c = 0; c < matriz[l].length; c++) {
                if (matriz[l][c] == simbolo) return new int[]{l, c};
            }
        }
        return null;
    }

    // Procura todos os tesouros
    public int[][] tesouros() {
        int qtd = 0;
        for (char[] linha : matriz) {
            for (char ch : linha) {
                if (ch == 'T') qtd++;
            }
        }

        int[][] lista = new int[qtd][];
        int i = 0;
        for (int l = 0; l < matriz.length; l++) {
            for (int c = 0; c < matriz[l].length; c++) {
                if (matriz[l][c] == 'T') lista[i++] = new int[]{l, c};
            }
        }
        return lista;
    }

    // Devolve o menor caminho entre dois pontos (ou null se não tiver)
    public int[][] menorCaminho(int[] origem, int[] destino) {
        int total = matriz.length * matriz[0].length;
        visitado = new boolean[matriz.length][matriz[0].length];
        caminho = new int[total][];
        melhor = new int[total][];
        tamanho = 0;
        tamanhoMelhor = 0;

        buscar(origem[0], origem[1], destino);

        if (tamanhoMelhor == 0) return null;

        // Copia só a parte usada
        int[][] resultado = new int[tamanhoMelhor][];
        for (int i = 0; i < tamanhoMelhor; i++) {
            resultado[i] = melhor[i];
        }
        return resultado;
    }

    private void buscar(int l, int c, int[] destino) {
        // Fora da matriz, parede ou já passou aqui
        if (l < 0 || l >= matriz.length || c < 0 || c >= matriz[0].length) return;
        if (matriz[l][c] == '#' || visitado[l][c]) return;

        caminho[tamanho] = new int[]{l, c};
        tamanho++;
        visitado[l][c] = true;

        if (l == destino[0] && c == destino[1]) {
            // Chegou: guarda se for o menor
            if (tamanhoMelhor == 0 || tamanho < tamanhoMelhor) {
                for (int i = 0; i < tamanho; i++) {
                    melhor[i] = caminho[i];
                }
                tamanhoMelhor = tamanho;
            }
        } else {
            buscar(l - 1, c, destino); // cima
            buscar(l + 1, c, destino); // baixo
            buscar(l, c - 1, destino); // esquerda
            buscar(l, c + 1, destino); // direita
        }

        // Volta para testar outros caminhos
        visitado[l][c] = false;
        tamanho--;
    }
}
