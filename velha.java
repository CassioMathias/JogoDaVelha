package desafios.jogoDaVelha;

import utils.*;

public class velha {

    public static String[][] criarMalha(String[][] tabuleiro) {
        // String tabuleiro[][] = new String[3][3];

        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro.length; j++) {
                tabuleiro[i][j] = " ";
            }
        }
        return tabuleiro;
    }

    public static void desenharMalha(String[][] tabuleiro) {

        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro.length; j++) {
                System.out.print("|" + tabuleiro[i][j] + "|");
            }
            System.out.println("");
        }
    }

    public static int jogadaJogador() {
        int jogada = leitura.lerInt("Qual posição do tabuleiro deseja jogar?: (1 a 9) ");
        return jogada;
    }

    public static int jogadaPC() {
        int jogada = random.gerarNumRandom(9)+1;
        return jogada;
    }

    public static int[] computarJogada(int jogada) {
        int[] posicaoTabuleiro = new int[2];
        // inteiroRecebido = jogadaJogador(0);
        switch (jogada) {
            case 1:
                posicaoTabuleiro[0] = 0;
                posicaoTabuleiro[1] = 0;
                break;
            case 2:
                posicaoTabuleiro[0] = 0;
                posicaoTabuleiro[1] = 1;
                break;
            case 3:
                posicaoTabuleiro[0] = 0;
                posicaoTabuleiro[1] = 2;
                break;
            case 4:
                posicaoTabuleiro[0] = 1;
                posicaoTabuleiro[1] = 0;
                break;
            case 5:
                posicaoTabuleiro[0] = 1;
                posicaoTabuleiro[1] = 1;
                break;
            case 6:
                posicaoTabuleiro[0] = 1;
                posicaoTabuleiro[1] = 2;
                break;
            case 7:
                posicaoTabuleiro[0] = 2;
                posicaoTabuleiro[1] = 0;
                break;
            case 8:
                posicaoTabuleiro[0] = 2;
                posicaoTabuleiro[1] = 1;
                break;
            case 9:
                posicaoTabuleiro[0] = 2;
                posicaoTabuleiro[1] = 2;
                break;

            default:
                break;
        }

        return posicaoTabuleiro;
    }

    public static boolean VerificaPosicaoVazia(String[][] tabuleiro, int[] posicaoJogada) {
        boolean posicaoVazia = false;
        if ((tabuleiro[posicaoJogada[0]][posicaoJogada[1]]).equals(" ")) {
            posicaoVazia = true;
        } else {
            posicaoVazia = false;
        }
        return posicaoVazia;
    }

    public static void main(String[] args) throws Exception {
        tela.limparTela();
        int[] posicaoJogada = new int[2];
        String[][] tabuleiro = new String[3][3];
        boolean posicaoVazia;

        criarMalha(tabuleiro);
        desenharMalha(tabuleiro);

        while (true) {
            posicaoJogada = computarJogada(jogadaJogador());
            posicaoVazia = VerificaPosicaoVazia(tabuleiro, posicaoJogada);
            if (posicaoVazia == false) {
                System.out.println("Posição ja jogada!");
                continue;
            }
            tabuleiro[posicaoJogada[0]][posicaoJogada[1]] = "x";

            tela.limparTela();
            desenharMalha(tabuleiro);

            while (true) {
                posicaoJogada = computarJogada(jogadaPC());
                posicaoVazia = VerificaPosicaoVazia(tabuleiro, posicaoJogada);
                if (posicaoVazia == false) {
                    continue;
                } else {
                    break;
                }
            }
            tabuleiro[posicaoJogada[0]][posicaoJogada[1]] = "o";

            tela.limparTela();
            desenharMalha(tabuleiro);
            // posicaoJogada = computarJogada(posicao);
        }
    }
}
