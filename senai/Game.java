package br.com.senai;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        //Configuração do Jogo
        Jogo jogo1 = new Jogo();

        jogo1.setSenha(1234, 5555);

        //Execução do Jogo
        apresentarSaudacao();
        String nome = coletarNome(leitor);
        problematizar();
        jogar(leitor, nome, jogo1.getTentativas(), jogo1.getNumeroSorteado());
        finalizarJogo();

        leitor.close();
    }//Fim do método main

    static void apresentarSaudacao() {
        System.out.println("Bem vindo ao jogo do SENAI.");
    }

    static String coletarNome(Scanner l) {
        System.out.println("Informe seu nome:");
        String nome = l.next();
        l.nextLine();
        System.out.println("Olá, " + nome + ".");
        return nome;
    }

    static void problematizar() {
        System.out.println("Nesse jogo você precisa descobrir o número sorteado.");
    }

    static void jogar(Scanner l, String n, int t, int nS) {
        System.out.println("Você terá " + t + " tentativas.");
        while (t > 0) {
            System.out.println("Digite um número entre 1 e 100.");
            int chute = l.nextInt();

            if (chute == nS) {
                System.out.println("🔥 Parabéns, " + n + ", você ganhou!");
                break;
            } else {
                // Calcula distância entre chute e número sorteado
                int distancia = Math.abs(chute - nS);

                // Categoria de proximidade
                if (distancia == 1) {
                    System.out.println("Fogo 🔥 (número vizinho!)");
                } else if (distancia <= 3) {
                    System.out.println("Muito quente (bem próximo!)");
                } else if (distancia <= 7) {
                    System.out.println("Quente (chegando!)");
                } else if (distancia <= 15) {
                    System.out.println("Neutro (ok...).");
                } else if (distancia <= 25) {
                    System.out.println("Frio (no caminho).");
                } else if (distancia <= 40) {
                    System.out.println("Muito frio (distante).");
                } else {
                    System.out.println("Congelante ❄ (muito distante).");
                }
            }

            t--;
            System.out.println("Tentativas restantes: " + t);
            if (t == 0) {
                System.out.println("☠ Que pena, " + n + ", você perdeu! O número era " + nS + ".");
            }
        }
    }

    static void finalizarJogo() {
        System.out.println("Fim de jogo");
    }

}//Fim da classe