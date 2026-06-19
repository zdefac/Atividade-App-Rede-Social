package com.mycompany.jogorpg;

public class Personagem {

    public String nome;
    public double vidaMaxima;
    public double vidaAtual;

//    Implemente um construtor padrão que define nome como "Herói",
//    vidaMaxima como 100.0 e vidaAtual como 0.0.
    
    public Personagem() {
        this.nome = "Heroi";
        this.vidaMaxima = 100.0;
        this.vidaAtual = 0.0;
    }
    
//    Implemente um construtor sobrecarregado que recebe nome e vidaMaxima
//    como parâmetros, iniciando vidaAtual com 0.0.
    
    public Personagem(String nome, double vidaMaxima) {
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = 0.0;
    }
    
//    O método curar(pontos) deve somar pontos à vidaAtual, sem ultrapassar
//    vidaMaxima. Retorne true se a cura foi realizada, ou false se o personagem já
//    estava com vida máxima.
    
    public boolean curar(double pontos) {

        if (this.vidaAtual == this.vidaMaxima) {
            return false;
        }

        this.vidaAtual += pontos;

        if (this.vidaAtual > this.vidaMaxima) {
            this.vidaAtual = this.vidaMaxima;
        }
        
        return true;
        
    }
    
//    O método sofrerDano(dano) deve subtrair dano de vidaAtual, sem deixá-la
//    negativa. Retorne true se o personagem sobreviveu (vidaAtual > 0), ou false se
//    foi derrotado.
    
    public boolean sofrerDano(double dano) {
        this.vidaAtual -= dano;

        if (this.vidaAtual <= 0) {
            this.vidaAtual = 0;
            return false;
        } else {
            return true;
        }
    }

}
