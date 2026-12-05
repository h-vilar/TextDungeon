package Enemies;

import Player.Jogador;

public abstract class Enemy {

    /*1 = normal (inicio),
      2 = preparação (qnd player erra/não ataca),
      3 = outro
     */
    public int DEF;
    public int DANO;
    public int state = 1;
    public int maxhp = 100;
    public int hp = maxhp;
    public String nome;
    public String cor;

    long drama = 10; //tempo pras descrições desse inimigo escreverem.

    public boolean Airborne; //se é aéreo ou está no ar agora~
    public boolean Waterlog; //se está na água ou molhado agora~

    public boolean Fiery = false;
    public boolean Fragile = false; //+ afetado por tremor
    public boolean Reflexive = false; //anti-projétil
    public boolean Toxic = false; //anti-melee
    public boolean AntiPhysic = false; //imune a dano físico
    public boolean AntiMagic = false; //imune a dano mágico

    public abstract void intro();
    public abstract void death();
    public abstract void Art();

    public abstract void ATTACK1(Jogador P1, Jogador P2);
    public abstract void ATTACK2(Jogador P1, Jogador P2);
    public abstract void ATTACK3(Jogador P1, Jogador P2);

    public abstract void state1();
    public abstract void state2();
    public abstract void state3();
}
