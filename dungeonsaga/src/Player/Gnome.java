package Player;

import Enemies.Angel;
import Enemies.Enemy;
import Enemies.Robot;
import Text.*;
import Sound.*;
import MainGame.*;

public class Gnome extends Jogador {

    public Gnome(int maxhp, String nome, int dano, int def){
        this.DANO = dano;
        this.DANOBASE = dano;
        this.DEF = def;
        this.cor = Cores.VERDE_AGUA;
        this.nome = nome;
        this.maxhp = maxhp;
        this.hp = maxhp;
        sinopse = "Uma criatura pequena e travessa da floresta e da magia para pregar peças em seus inimigos e ajudar seus" +
                " aliados em combate. Apesar de pequena, tem a determinação de um gigante!\n\n";

    }
    //energia abissal
    public void habilidade1(Enemy enemy, Jogador aliado) {
        if(enemy instanceof Angel){
            enemy.hp-=DANO*2;
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
        } else {
            enemy.hp-=DANO;
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
        }
        if(enemy instanceof Enemies.Boss){
              enemy.hp+=DANO;
            Musica.efeito("sound/wrong.wav");
            enemy.state = 3;
        }
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }
    
    //bola de fogo abaixo
    public void habilidade2(Enemy enemy, Jogador aliado) {
        if(!enemy.Airborne){
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
            enemy.hp-=DANO*2;
        } else {
            Musica.efeito("sound/wrong.wav");
            enemy.state = 3;
        }
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        
    }
    
    //bola de fogo acima
    public void habilidade3(Enemy enemy, Jogador aliado) {
         if(enemy.Airborne){
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
            enemy.hp-=DANO*2;
            enemy.state = 2;
            enemy.Airborne=false;
        }else{
            Musica.efeito("sound/wrong.wav");
            enemy.state = 3;
        }
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }
    
    //arcoiris (energia celestial)
    public void habilidade4(Enemy enemy, Jogador aliado) {
        this.DEF++;
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        mini();
        TextDungeon.piscar(Cores.MAGENTA_BRILHANTE+"  Arco-Íris!", 90, 10);
        if(enemy instanceof Enemies.Boss){
            enemy.hp-=100;
        } else {
            enemy.hp-=1;
            enemy.state = 2;
        }
        if(enemy instanceof Angel){
            enemy.hp+=DANO;
            Musica.efeito("sound/wrong.wav");
            enemy.state = 3;
        }
        Historia.ultimate();
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }

    public void options() {
        System.out.println(Cores.RESET+Cores.FUNDO_VERDE);
        System.out.printf("Insira o número: O que a Gnomia fará?\n");
        System.out.println("   1. Ataque: Maldição (Abissal)");
        System.out.println("   2. Ataque: Bola de Fogo Abaixo");
        System.out.println("   3. Ataque: Bola de Fogo Acima");
        System.out.println("   4. Fusão: Arco-Íris (Celestial)"+Cores.RESET);
    }
    
    public void mini(){
        System.out.println(cor);
        System.out.println("          ⠀⠀⠀⣤⣘⡤⠗⢮⣰⡌⠀⠀⠀⠀⠀⠀⠀⠀⠀⠤⢀⠲⠄⢲⡖⠢⠄⡀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⢀⡴⢟⣸⠾⣮⡱⢣⠌⠀⠠⠀⠀⠀⠀⠀⠀⢐⠊⣴⢎⣹⢏⡲⢦⠜⠤⠀⠀⠀");
        System.out.println("          ⠀⠀⠁⢾⡤⠿⣷⡟⢉⣷⠈⡀⠄⣀⣤⣤⡤⡀⢊⡍⢺⠄⣿⡙⠺⣽⠊⢧⡘⠄⡀⠀");
        System.out.println("          ⠀⠀⠠⢌⠛⢦⢼⡟⡺⡁⡁⣄⡾⠿⣿⠯⣄⣼⡆⢁⠊⣶⠋⢾⣳⠏⣽⡁⡘⠀⠀⠀");
        System.out.println("          ⠀⠀⢀⠈⠂⢸⡆⣿⠀⠀⠀⠀⠀⣾⣿⣿⣖⣾⣿⡈⠢⡑⣹⢺⢖⣋⠂⢴⡁⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠂⠀⠃⢽⣇⠀⠀⠀⠀⣼⣿⣿⡿⣿⣿⣿⣶⢠⣭⢼⡨⠍⢡⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠘⢾⣧⢰⣤⣾⣿⡇⢂⠁⣿⣿⣿⣿⣿⣿⠀⠐⡐⢀⠂⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⣾⣿⣿⣿⣇⡄⣮⣿⠟⣿⣿⣿⣿⠀⠉⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠘⣿⣿⣿⣿⣹⣿⢻⢻⣿⣇⠈⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⡿⠁⣿⢺⢸⠅⣿⣷⡀⠈⢿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⡏⠀⠀⣿⠘⠈⡖⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⣳⡀⢰⡟⢀⠀⢇⢹⣿⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⢹⡅⢾⣏⠀⡇⠈⠆⣿⣿⣧⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠘⣧⣿⢆⡃⠼⠀⢸⢸⣿⣿⣧⡄⠀⢀⣠⡀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⣀⠀⠠⢀⣼⣤⣿⠋⡴⢡⠘⢣⠄⠣⡹⣿⣿⣿⣷⣾⣥⡄⡠⠄⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠒⠨⠍⠛⠟⠻⠟⡷⢿⣧⡼⣧⣤⣹⣤⣵⢯⣿⠿⠿⠻⠿⠛⠃⠗⠀⠀⠀");
    }
}
