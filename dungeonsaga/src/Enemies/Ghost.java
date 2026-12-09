package Enemies;

import MainGame.Jogo;
import MainGame.Main;
import Player.Jogador;
import Sound.*;
import Text.Cores;
import Text.TextDungeon;

public class Ghost extends Enemy {

    //antiphysic (buff)
    public Ghost(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.maxhp = maxhp;
        this.nome = nome;
        this.DANO = dano;
        this.cor = Cores.AZUL_BRILHANTE;
        this.drama = 40;

        this.AntiPhysic = true;
    }

    public void intro() {
        String desc = Cores.AZUL+"      Na frente de vocês, o ar fica subitamente gelado... uma névoa se condensa até formar" +
                " uma figura translúcida e flutuante, com um rosto distorcido que parece sofrer. Seria este o espírito de" +
                " algum aventureiro que não teve tanta sorte? Será que esse fantasma é tão inofensivo quanto parece?"+Cores.AZUL_BRILHANTE;
        TextDungeon.escrever(desc, drama);
    }

    public void death() {
        TextDungeon.clean();
        Musica.parar();
        TextDungeon.espera(2500);
        System.out.printf("\n\n\n\n\n");
        down();
        TextDungeon.escrever(Cores.AZUL+"      O corpo etéreo do fantasma começa a se dissolver em uma névoa azulada, que se espalha" +
                " pelo corredor e desaparece em poucos segundos. Pelo visto, até as criaturas aparentemente inofensivas" +
                " guardam segredos aqui nessa masmorra...", 60);
        TextDungeon.escrever(Cores.RESET+"\n\n\n                  O caminho está livre.", 60);
        TextDungeon.espera(3000);
    }

    public void Art() {
        System.out.println(Cores.AZUL_BRILHANTE);
    }
    
    public void prep(){
        System.out.println(Cores.AZUL_BRILHANTE);
    }
    
    public void down(){
        System.out.println(Cores.AZUL_BRILHANTE);
    }

    public void ATTACK1(Jogador P1, Jogador P2) {//idle
        Musica.efeito("sound/damagewip.wav");
        switch (Jogo.criarNumeroAleatorio(1)){
            case 0: P1.hp-=DANO; break;
            case 1: P2.hp-=DANO; break;
        }
    }

    public void ATTACK2(Jogador P1, Jogador P2) {//nerf
        Musica.efeito("sound/damagewip.wav");
        switch (Jogo.criarNumeroAleatorio(1)){
            case 0: P1.hp-=DANO/2; break;
            case 1: P2.hp-=DANO/2; break;
        }
    }

    public void ATTACK3(Jogador P1, Jogador P2) {//buff
        P1.hp-=DANO*2;
        P2.hp-=DANO*2;

        // tsunami (otimizar)
        Musica.efeito("sound/damagewip.wav");
        for (int i = 0; i < 300; i++) {
            System.out.printf(Cores.AZUL+"░░░░░░░░░░░░░░░░░░░░░░░▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒░░░░░░░░░░░░░░░░░░░░░░░");
            try {Thread.sleep(5);} catch (Exception e) {}
        }
        TextDungeon.screenhit(Cores.AZUL_BRILHANTE);
    }

    public void state1() {//idle
        Art();
        switch(Jogo.criarNumeroAleatorio(2)){
            case 0:TextDungeon.escrever(Cores.AZUL+"     O fantasma flutua em sua direção, deixando um rastro de ar gélido" +
                " por onde passa..."+Cores.AZUL_BRILHANTE, drama); break;
            case 1:TextDungeon.escrever(Cores.AZUL+"     O fantasma solta um lamento arrastado -- parece estar chamando por alguém." +
            "\n\n     ou será isso algum tipo de ataque?"+Cores.AZUL_BRILHANTE, drama); break;
            case 2:TextDungeon.escrever(Cores.AZUL+"     Logo em seguida, seu corpo ondula freneticamente... Dá pra notar uma"+
            " rápida expansão da névoa ao redor do fantasma conforme ele se aproxima!"+Cores.AZUL_BRILHANTE, drama); break;
        }
    }

    public void state2() {//nerf
        down();
        TextDungeon.escrever(Cores.AZUL+"Você acerta o golpe e, apesar do corpo etéreo, você" +
                " sente que acertou em cheio. O fantasma recua..."+Cores.AZUL_BRILHANTE, drama);
    }

    public void state3() {//buff
        prep();
        TextDungeon.escrever(Cores.AZUL+" O fantasma se aproveita da oportunidade e começa a se transformar!\n\n" +
                "            Sua névoa começa a se expandir, dobrando de tamanho -- mãos e rostos espectrais emergem" +
                " do corpo, formando agora uma silhueta gigantesca e amedrontadora. Ele parece pronto para atacar!"+Cores.AZUL_BRILHANTE, drama);
    }
}
