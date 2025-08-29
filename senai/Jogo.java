package br.com.senai;

public class Jogo {
    //Propriedades ou atributos
    private int tentativas = 7; // Aumentado para dar mais chances
    private int numeroSorteado = (int) (Math.random() * 100 + 1);
    private int senha = 1234;

    //Construtores
    public Jogo() {}

    public Jogo(int t, int nS) {
        tentativas = t;
        numeroSorteado = nS;
    }

    //Métodos ou comportamentos
    public int getTentativas() {
        return tentativas;
    }

    public void setTentativas(int t) {
        tentativas = t;
    }

    public int getNumeroSorteado() {
        return numeroSorteado;
    }

    public void setNumeroSorteado(int nS) {
        numeroSorteado = nS;
    }

    public void setSenha(int p, int nP) {
        if (p == senha) {
            senha = nP;
        } else {
            System.out.println("Senha incorreta!");
        }
    }
}