package com.mycompany.jogorpg;
public class JogoRPG {

    public static void main(String[] args) {
        
//    Instancie um objeto Personagem com nome e vidaMaxima informados pelo
//    usuário pelo teclado.

    Personagem p1 = new Personagem(Input.st("Nome do personagem: "), Input.db("Vida maxima: "));

//    Instancie um objeto Jogador usando o construtor sobrecarregado, passando o
//    objeto Personagem criado no passo anterior.

    Jogador j1 = new Jogador(Input.st("Apelido do Jogador: "), Input.in("Numero do jogador:     "), p1);

//    Instancie um segundo Jogador usando o construtor padrão.

    Jogador j2 = new Jogador();

//    Chame curar no personagem do primeiro jogador para iniciar com vida cheia.

    p1.curar(p1.vidaMaxima);

//    Chame curar no personagem do segundo jogador para iniciar com vida cheia.

    j2.personagem.curar(j2.personagem.vidaMaxima);

//    Chame atacar(alvo, dano) e atacar(alvo, dano, critico) no primeiro jogador,
//    passando o personagem do segundo como alvo.

    j1.atacar(j2.personagem, 50.0);
    j1.atacar(j2.personagem, 50.0, true);

//    Chame evoluir() no primeiro jogador.

    j1.evoluir();

//    Exiba ao final todos os atributos dos dois objetos Jogador e seus respectivos
//    Personagem.

        System.out.println("\n--- STATUS JOGADOR 1 ---");
        System.out.println("Jogador: " + j1.apelido + " | Nível: " + j1.nivel + " | Pontuação: " + j1.pontuacao);
        System.out.println("Personagem: " + j1.personagem.nome + " | Vida: " + j1.personagem.vidaAtual + "/" + j1.personagem.vidaMaxima);

        System.out.println("\n--- STATUS JOGADOR 2 ---");
        System.out.println("Jogador: " + j2.apelido + " | Nível: " + j2.nivel + " | Pontuação: " + j2.pontuacao);
        System.out.println("Personagem: " + j2.personagem.nome + " | Vida: " + j2.personagem.vidaAtual + "/" + j2.personagem.vidaMaxima);
        
    }
    
    
}