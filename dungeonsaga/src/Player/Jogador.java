package Player;

import Enemies.Enemy;

public abstract class Jogador {

    public int DEF;
    public int DANO;
    public int maxhp;
    public int hp;
    public String sinopse;
    public String nome;
    public String cor;

    //todos os herois tem 4 habilidades
    public abstract void habilidade1(Enemy enemy, Jogador aliado);
    public abstract void habilidade2(Enemy enemy, Jogador aliado);
    public abstract void habilidade3(Enemy enemy, Jogador aliado);
    public abstract void habilidade4(Enemy enemy, Jogador aliado);

    public abstract void mini(); //mostrar miniatura

    public abstract void options(); //mostra as skills como opção de texto;
}
