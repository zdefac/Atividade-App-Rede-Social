package com.mycompany.jogorpg;

public class Jogador {
    
    public Personagem personagem;
    public String apelido;
    public int nivel;
    public double pontuacao;
    
//    Implemente um construtor padrão que define apelido como "Visitante", nivel
//    como 1, pontuacao como 0.0 e instancia um Personagem com o construtor
//    padrão.
    
    public Jogador () {
        this.apelido = "Visitante";
        this.nivel = 1;
        this.pontuacao = 0.0;
        this.personagem = new Personagem();
    }
    
//    Implemente um construtor sobrecarregado que recebe apelido, nivel e um
//    objeto do tipo Personagem como parâmetros (variável de referência como
//    parâmetro de construtor).
    
    public Jogador (String apelido, int nivel, Personagem personagem) {
        this.apelido = apelido;
        this.nivel = nivel;
        this.pontuacao = 0;
        this.personagem = personagem;
    }
    
//    Implemente sobrecarga do método atacar:
//        ▪ atacar(alvo, dano) — aplica dano ao personagem alvo chamando
//        alvo.sofrerDano(dano). Se o personagem for derrotado, soma 50.0 à
//        pontuacao do jogador. Retorne o valor retornado por sofrerDano.
//        ▪ atacar(alvo, dano, critico) — se critico for true, dobra o valor de dano antes
//        de chamar a versão simples de atacar. Ambas as versões recebem um
//        objeto Personagem como parâmetro de método.

    public boolean atacar(Personagem alvo, double dano) {
        
        boolean sobreviveu = alvo.sofrerDano(dano);
        
        if (!sobreviveu) {
            this.pontuacao += 50.0;
        }
        
        return sobreviveu;
    }
    
    public boolean atacar(Personagem alvo, double dano, boolean critico) {
        
        if (critico) {
            dano *= 2;
        }
        
        return atacar(alvo, dano);
    }
    
//    O método evoluir() deve incrementar o nivel do jogador em 1 e exibir uma
//    mensagem de congratulações.

    public void evoluir() {
        this.nivel += 1;
        System.out.println("Seu nivel aumentou em 1, parabens!");
    }
    
}
