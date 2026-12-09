package Text;

import Enemies.Enemy;
import MainGame.*;
import Player.Jogador;
import java.util.ArrayList;
import Sound.Musica;

public class TextDungeon implements Jogo {
    
    static int round = 0;
    public static void batalha(Jogador P1, Jogador P2, Enemy Enemy){
        
        boolean inicio = true;
        boolean batalha = true;
        
        if(P1.DANO!=P1.DANOBASE){P1.DANO=P1.DANOBASE;}
        if(P2.DANO!=P2.DANOBASE){P2.DANO=P2.DANOBASE;}
        
        P1.hp=P1.maxhp;
        P2.hp=P2.maxhp;
        
        while(batalha){

            if(P1.DEF!=0) P1.DEF=0; //como as defesas são por causa de habilidades,
            if(P2.DEF!=0) P2.DEF=0; //elas tem que voltar pro 0 dps do ataque.

            TextDungeon.clean();
            hpbars(P1, P2);
            
            if(inicio) {
                Enemy.Art();
                Enemy.intro(); inicio = false;
            } else {
                switch (Enemy.state){
                    case 1: Enemy.state1(); break;
                    case 2: Enemy.state2(); break;
                    case 3: Enemy.state3(); break;
                }
            }

            enemyhpbar(Enemy);

            P1.options(); //System.out.printf(Cores.AZUL+"   5. TENTAR ULTIMATE");
            int n1 = Main.opcao(1, 4);
            switch (n1){
                case 1: P1.habilidade1(Enemy, P2);break;
                case 2: P1.habilidade2(Enemy, P2);break;
                case 3: P1.habilidade3(Enemy, P2);break;
                case 4: P1.habilidade4(Enemy, P2);break;
                //case 5: if(round>2){P1.ULTIMATE();}break;
            }

            if(P1.hp<=0||P2.hp<=0){Historia.GameOver();} //checar se algum player se matou
            
            if(Enemy.hp<=0){ Enemy.death(); return; }
            switch(Enemy.state){
                case 1: Enemy.state1(); break;
                case 2: Enemy.state2();break;
                case 3: Enemy.state3(); break;
            }

            enemyhpbar(Enemy);

            P2.options(); System.out.printf(Cores.AZUL+"\n   5. TROCAR HERÓIS DE POSIÇÕES");
            int n2 = Main.opcao(1, 5);
            switch (n2){
                case 1: P2.habilidade1(Enemy, P1); break;
                case 2: P2.habilidade2(Enemy, P1); break;
                case 3: P2.habilidade3(Enemy, P1); break;
                case 4: P2.habilidade4(Enemy, P1); break;
                case 5: Jogador temp = P1; P1=P2; P2=temp; break;
            }

            if(P1.hp<=0||P2.hp<=0){Historia.GameOver();} //checar se algum player se matou

            if(Enemy.hp<=0){ Enemy.death(); return; }
            switch (Enemy.state){
                case 1: Enemy.ATTACK1(P1, P2); Enemy.state = 2; break;
                case 2: Enemy.ATTACK2(P1, P2); Enemy.state = 1; break;
                case 3: Enemy.ATTACK3(P1, P2); Enemy.state = 1; break;
            }
            
            if(P1.hp<=0&&P1.DEF>0){P1.hp=1;}
            if(P2.hp<=0&&P2.DEF>0){P2.hp=1;}

            if(P1.hp<=0||P2.hp<=0){
                Historia.GameOver();
                batalha = false; //so pro intellij parar de reclamar
            }

            round++;
        }
    }



    public static void hpbars(Jogador P1, Jogador P2){
        //não deixar passar do máximo
        if(P1.hp>P1.maxhp){ P1.hp = P1.maxhp; }
        if(P2.hp>P2.maxhp){ P2.hp = P2.maxhp; }
        
        System.out.println();
        for(int k = 0; k<P1.hp; k++){
            System.out.printf(P1.cor);
            System.out.printf("\r  {%d} %s %d/%d ",P1.DANO, P1.nome,k+1,P1.maxhp);
        }System.out.printf("░▒▓");
        for(int k = 0; k<P1.hp; k++){
            System.out.printf("█");
        } System.out.printf("▓▒░");
        System.out.printf("\n");

        System.out.printf(" ".repeat(93)+Cores.RESET+Cores.FUNDO_BRANCO_BRILHANTE+Cores.AZUL_ESCURO+"▓▒░ROUND %d░▒▓"+Cores.RESET, round);
        
        System.out.printf("\n");
        for(int k = 0; k<P2.hp; k++){
            System.out.printf(P2.cor);
            System.out.printf("\r  {%d} %s %d/%d ",P2.DANO, P2.nome,k+1,P2.maxhp);
        } System.out.printf("░▒▓");
        for(int k = 0; k<P2.hp; k++){
            System.out.printf("█");
        } System.out.printf("▓▒░");
    }

    public static void enemyhpbar(Enemy enemy){
        //não deixar passar do máximo
        if(enemy.hp>enemy.maxhp) { enemy.hp=enemy.maxhp; }

        System.out.printf("\n\n");
        System.out.printf(enemy.cor);
        for(int k = 0; k<enemy.hp; k++){
            try{Thread.sleep(5);}catch(Exception e){}
            System.out.printf("\r  {%d} %s %d/%d ",enemy.DANO, enemy.nome, k+1, enemy.maxhp);
            //System.out.printf("\r                     ");
        }
        System.out.printf("░▒▓");
        for(int k = 0; k<enemy.hp; k++){
            try{Thread.sleep(15);}catch(Exception e){}
            System.out.printf("█");
        }
        System.out.printf("▓▒░");
        System.out.printf("\n\n");
    }

    public static void escrever(String texto, long millis){ //maquina de escrever
        for (Character c : texto.toCharArray()) {
            System.out.print(c);
            if (!Character.isWhitespace(c)) {
                try {
                    Thread.sleep(millis); 
                } catch (Exception e) {}
            }
        }
    }

    public static void piscar(String texto, long millis, int vezes){ //exp wip
        for (int i = 0; i < vezes; i++) { //90 millis acho bom, 6 vezes tb
            System.out.printf("\r%s", texto);
            System.out.flush();
            try {
                Thread.sleep(millis);
            } catch (Exception e) {}
            System.out.printf("\r                                            ");
            System.out.flush();
            try {
                Thread.sleep(millis);
            } catch (Exception e) {}
        }
    }

    public static void clean() {
        System.out.print("\033[H\033[2J"); System.out.flush();}

    public static void screenhit(String cor){
        Musica.efeito("sound/slash.wav"); //algum outro..?
        System.out.flush();
        System.out.printf(Cores.RESET);
        for (int i = 0; i < 100; i++) {
            System.out.printf(cor+"████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████");
            try {Thread.sleep(1);} catch (Exception e) {}
        }
        System.out.printf(Cores.RESET);
        clean();
    }

    public static void screenhit2(){
        //espera(1000);
        Musica.efeito("sound/click2.wav"); //algum outro..?
        System.out.flush();
        System.out.printf(Cores.RESET);
        for (int i = 0; i < 100; i++) {
            System.out.printf(Cores.FUNDO_AZUL+"  ".repeat(100));
            try {Thread.sleep(1);} catch (Exception e) {}
        }
        System.out.printf(Cores.RESET);
        clean();
        //espera(1000);
    }

    public static void espera(long millis){
        try{Thread.sleep(millis);}catch(Exception e){}
    }
































    @Override
    public void jogarTurno(Jogador jogador) {
    }

    @Override
    public ArrayList<Jogador> iniciarjogo() {
        return null;
    }

    @Override
    public boolean jogoAcabou() {
        return false;
    }
    
    void pontuacao(){}

}
