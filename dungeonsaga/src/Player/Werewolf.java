package Player;

import Enemies.Enemy;
import Sound.Musica;
import Text.Cores;
import Text.TextDungeon;

public class Werewolf extends Jogador {

    public Werewolf(int maxhp, String nome, int dano, int def){
        this.DANO = dano;
        this.DEF = def;
        this.cor = Cores.AMARELO;
        this.maxhp = maxhp;
        this.nome = nome;
        this.hp = maxhp;
        sinopse = "Um enorme monstro folclórico, mais conhecido como ''o Pé Grande'' o Werewolf é extremamente forte em força bruta" +
                " e também resistente, mas carece de inteligência.\n\n";
    }

    //apresenta as características dos personagens
    //(nome, descrição, idade) e qual regra modifica.


    //mét0dos para reescrever a regra a
    //ser aplicada para o Player.Jogador em questão.
    void adicionaRegra(){

    }
    void modificaRegra() {

    }
    void sorteiaRegra(){

    }

    @Override
//soco direto
    public void habilidade1(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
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
        TextDungeon.hpbars(this, aliado);

        //passiva();
    }

    @Override
//tremor
    public void habilidade2(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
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
        //passiva();
    }

    @Override
//proteger aliado
    public void habilidade3(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        aliado.DEF++;
        enemy.state=3;
        //passiva();
    }

    @Override
//arremessar pedra
    public void habilidade4(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        if(!enemy.Reflexive){
            enemy.hp-=DANO;
            if(enemy.Airborne){
                enemy.state=2; enemy.Airborne=false;
            }
        }else{
            this.hp-=DANO;
            Musica.efeito("sound/wrong.wav");
        }
        TextDungeon.hpbars(this, aliado);

        //passiva();
    }


    @Override
    public void options() {

        System.out.println(Cores.RESET+Cores.FUNDO_AMARELO);
        System.out.printf("Insira o número: O que Werewolf fará?\n");
        System.out.println("   1. Soco direto");
        System.out.println("   2. Tremor/Stomp");
        System.out.println("   3. Proteger aliado");
        System.out.println("   4. Arremessar rocha"+Cores.RESET);
    }
    
    public void mini(){
        System.out.println(cor);
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣠⣦⢶⣶⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⣿⣿⣿⢯⣟⡾⣽⡿⣿⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣶⣏⢷⡹⣾⣯⣟⣿⣷⣻⡗⣏⠿⣶⣖⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⢀⣼⡾⢶⡶⣯⣿⣞⣾⣣⢟⣷⣿⣿⣿⢻⡷⣝⢮⣟⡵⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⣴⣿⢻⣜⣿⣟⣶⣭⣿⣿⣿⣿⣿⣿⣿⢮⡿⣽⣻⣳⠾⣽⣾⣿⣧⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⢀⡿⣎⣷⡿⠿⠉⠉⠩⣿⣿⣿⣿⣛⣿⣿⣯⣿⣽⣿⣯⣽⣾⣿⣿⣧⣟⣷⡀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⢀⣠⢶⣾⣵⣻⢇⠀⠀⠀⠀⠀⣿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⢿⣶⠯⠛⠿⢿⢿⣾⡟⣶⣿⣧⣦⠀⠀⠀");
        System.out.println("⠀⣼⣻⠿⠿⠿⠿⠿⡶⠀⠀⢀⣤⣿⣿⣿⣿⣿⣿⣿⡿⠿⠋⠨⣿⣼⡗⠀⠀⠀⠸⢧⠿⠿⢿⣿⣿⡶⠀⠀");
        System.out.println("⢠⣿⣿⣤⡀⠀⠀⠀⢃⣠⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⣧⣤⣀⠀⠉⠛⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⡿⠃⠀⠀");
        System.out.println("⠀⣿⣷⣯⣟⣶⣻⣶⣿⣿⣿⢻⡷⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠈⠹⠿⣿⣿⣿⣿⠟⣿⣞⣯⠿⣽⣿⣿⠿⠿⣿⣿⣿⣿⣿⣿⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠁⢀⣴⣾⢟⡾⣿⡿⠉⠀⠀⠀⠉⠉⣻⣿⣿⣿⣿⣿⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⢀⣴⣿⣿⣿⣾⡽⠛⠀⠀⠀⠀⠀⢸⣿⣿⡿⠿⠿⠛⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⣼⣿⡟⠙⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀⠈⢿⣿⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⣾⣟⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⡿⣿⣿⡿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠰⢿⡿⢾⠿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
}





