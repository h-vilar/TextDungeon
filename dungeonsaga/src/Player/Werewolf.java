package Player;

import Enemies.Enemy;
import Sound.Musica;
import Text.Cores;
import Text.TextDungeon;

public class Werewolf extends Jogador {

    public Werewolf(int maxhp, String nome, int dano, int def){
        this.DANO = dano;
        this.DANOBASE = dano;
        this.DEF = def;
        this.cor = Cores.AMARELO;
        this.maxhp = maxhp;
        this.nome = nome;
        this.hp = maxhp;
        sinopse = "Um enorme monstro carnívoro, que antes era um homem comum: o Lobisomem é extremamente forte em força bruta" +
                " e também resistente, mas carece de inteligência. O Lobisomem pode proteger o aliado da morte.\n\n";
    }



    @Override
//soco direto
    public void habilidade1(Enemy enemy, Jogador aliado) {
        if(!enemy.Airborne){
            if(enemy.Toxic){
                this.hp-=DANO; //tomou o proprio dano
                Musica.efeito("sound/wrong.wav");
            } else {
                enemy.hp-=DANO*2;
                TextDungeon.screenhit(cor);
                //screenhit ja da slash acho
            }
        }else{
            Musica.efeito("sound/wrong.wav");
            enemy.state=3;}
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);

        //passiva();
    }

    @Override
//tremor
    public void habilidade2(Enemy enemy, Jogador aliado) {
        if(!enemy.Airborne){
            if(enemy.Fragile){
                enemy.hp-=DANO*2;
                TextDungeon.screenhit(cor);
                enemy.state = 2;
            } else {
                enemy.hp-=DANO;
            }
        } else {enemy.state=3;//miss
        }
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }

    @Override
//proteger aliado
    public void habilidade3(Enemy enemy, Jogador aliado) {
        aliado.DEF++;
        enemy.state = 3;
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        Musica.efeito("sound/enchant.wav");
        System.out.printf("\n\n"+cor);
        mini();
        TextDungeon.piscar(Cores.AMARELO_BRILHANTE+"  Proteção do lobisomem: +100 DEF!", 90, 10);
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }

    @Override
//arremessar pedra
    public void habilidade4(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        if(!enemy.Reflexive){
            enemy.hp-=DANO;
            TextDungeon.screenhit(cor);
            if(enemy.Airborne){
                enemy.hp-=DANO;
                enemy.state=2; enemy.Airborne=false;
            }
        }else{
            this.hp-=DANO;
            Musica.efeito("sound/wrong.wav");
        }
        TextDungeon.hpbars(this, aliado);
    }


    @Override
    public void options() {

        System.out.println(Cores.RESET+Cores.FUNDO_AMARELO);
        System.out.printf("Insira o número: O que o Lobo fará?\n");
        System.out.println("   1. Ataque: Soco direto");
        System.out.println("   2. Ataque: Tremor/Stomp");
        System.out.println("   3. Defesa: Proteger aliado");
        System.out.println("   4. Ataque: Arremessar rocha"+Cores.RESET);
    }
    
    public void mini(){
        System.out.println(cor);
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣠⣦⢶⣶⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⣿⣿⣿⢯⣟⡾⣽⡿⣿⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣶⣏⢷⡹⣾⣯⣟⣿⣷⣻⡗⣏⠿⣶⣖⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⢀⣼⡾⢶⡶⣯⣿⣞⣾⣣⢟⣷⣿⣿⣿⢻⡷⣝⢮⣟⡵⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⣴⣿⢻⣜⣿⣟⣶⣭⣿⣿⣿⣿⣿⣿⣿⢮⡿⣽⣻⣳⠾⣽⣾⣿⣧⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⢀⡿⣎⣷⡿⠿⠉⠉⠩⣿⣿⣿⣿⣛⣿⣿⣯⣿⣽⣿⣯⣽⣾⣿⣿⣧⣟⣷⡀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⢀⣠⢶⣾⣵⣻⢇⠀⠀⠀⠀⠀⣿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⢿⣶⠯⠛⠿⢿⢿⣾⡟⣶⣿⣧⣦⠀⠀⠀");
        System.out.println("          ⠀⣼⣻⠿⠿⠿⠿⠿⡶⠀⠀⢀⣤⣿⣿⣿⣿⣿⣿⣿⡿⠿⠋⠨⣿⣼⡗⠀⠀⠀⠸⢧⠿⠿⢿⣿⣿⡶⠀⠀");
        System.out.println("          ⢠⣿⣿⣤⡀⠀⠀⠀⢃⣠⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⣧⣤⣀⠀⠉⠛⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⡿⠃⠀⠀");
        System.out.println("          ⠀⣿⣷⣯⣟⣶⣻⣶⣿⣿⣿⢻⡷⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠈⠹⠿⣿⣿⣿⣿⠟⣿⣞⣯⠿⣽⣿⣿⠿⠿⣿⣿⣿⣿⣿⣿⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠁⢀⣴⣾⢟⡾⣿⡿⠉⠀⠀⠀⠉⠉⣻⣿⣿⣿⣿⣿⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⢀⣴⣿⣿⣿⣾⡽⠛⠀⠀⠀⠀⠀⢸⣿⣿⡿⠿⠿⠛⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⣼⣿⡟⠙⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀⠈⢿⣿⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⣾⣟⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⡿⣿⣿⡿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠰⢿⡿⢾⠿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
}





