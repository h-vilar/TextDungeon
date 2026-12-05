package Enemies;

import Player.Jogador;
import Text.Cores;

public class Angel extends Enemy{

    //airborne (mix) + antimagic (buff)
    public Angel(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.maxhp = maxhp;
        this.nome = nome;
        this.DANO = dano;
        this.cor = Cores.RESET;

        this.Airborne = true;
        this.AntiMagic = true;
    }

    @Override
    public void intro() {

    }

    @Override
    public void death() {

    }

    @Override
    public void Art() {

    }

    @Override
    public void ATTACK1(Jogador p1, Jogador p2) {

    }

    @Override
    public void ATTACK2(Jogador p1, Jogador p2) {

    }

    @Override
    public void ATTACK3(Jogador p1, Jogador p2) {

    }

    @Override
    public void state1() {

    }

    @Override
    public void state2() {

    }

    @Override
    public void state3() {

    }
}
