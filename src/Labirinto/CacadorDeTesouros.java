package Labirinto;

// Guloso: sempre vai no tesouro mais perto, depois vai para a saída
public class CacadorDeTesouros {

    public static void acharCaminho(Labirinto lab) {
        int[] atual = lab.procurar('S');
        int[] saida = lab.procurar('E');

        // Se não tem caminho até a saída, para aqui
        if (lab.menorCaminho(atual, saida) == null) {
            System.out.println("Não há saída possível!");
            return;
        }

        int[][] tesouros = lab.tesouros();
        boolean[] pegou = new boolean[tesouros.length];
        String percurso = "S";
        int coletados = 0;

        while (true) {
            // Acha o tesouro mais perto
            int[][] maisPerto = null;
            int escolhido = -1;
            for (int i = 0; i < tesouros.length; i++) {
                if (pegou[i]) continue;
                int[][] caminho = lab.menorCaminho(atual, tesouros[i]);
                if (caminho != null && (maisPerto == null || caminho.length < maisPerto.length)) {
                    maisPerto = caminho;
                    escolhido = i;
                }
            }

            // Acabaram os tesouros
            if (escolhido == -1) break;

            // Anda até o tesouro (pula o primeiro, que é onde o herói já está)
            for (int i = 1; i < maisPerto.length; i++) {
                percurso += " → (" + maisPerto[i][0] + "," + maisPerto[i][1] + ")";
            }
            percurso += " → T";
            coletados++;
            pegou[escolhido] = true;
            atual = tesouros[escolhido];
        }

        // Vai para a saída (a última posição é o E)
        int[][] ateSaida = lab.menorCaminho(atual, saida);
        for (int i = 1; i < ateSaida.length - 1; i++) {
            percurso += " → (" + ateSaida[i][0] + "," + ateSaida[i][1] + ")";
        }
        percurso += " → E";

        System.out.println("Caminho percorrido: " + percurso);
        System.out.println("Tesouros coletados: " + coletados);
    }
}
