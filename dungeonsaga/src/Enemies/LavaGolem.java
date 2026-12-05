package Enemies;

import Player.Jogador;
import Text.Cores;

public class LavaGolem extends Enemy {

    //fiery (nerf) + toxic (buff)
    public LavaGolem(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.maxhp = maxhp;
        this.nome = nome;
        this.DANO = dano;
        this.cor = Cores.LARANJA_avBRILHANTE;

        this.Fiery = true;
        this.Toxic = true;
    }

    @Override
    public void ATTACK1(Jogador p1, Jogador p2){

    }
    @Override
    public void ATTACK2(Jogador p1, Jogador p2){

    }
    @Override
    public void ATTACK3(Jogador p1, Jogador p2){

    }

    @Override
    public void state1(){

    }
    @Override
    public void state2(){

    }
    @Override
    public void state3(){

    }

    @Override
    public void intro() {

    }

    @Override
    public void death() {

    }

    @Override
    public void Art() {
        System.out.println(Cores.VERDE_BRILHANTE);
    }
}
