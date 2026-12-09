package Player;

import Enemies.Enemy;
import Sound.*;
import Text.Cores;
import Text.TextDungeon;

public class Fairy extends Jogador {

    public Fairy(int maxhp, String nome, int dano, int def){
        this.DANO = dano;
        this.DANOBASE = dano;
        this.DEF = def;
        this.cor = Cores.ROSA;
        this.nome = nome;
        this.maxhp = maxhp;
        this.hp = maxhp;
        sinopse = "Uma alada e delicada criatura da floresta mágica, a Fada não é muito forte... porém tem um" +
                " ótimo alcance contra qualquer inimigo e incríveis poderes de cura. A fada se regenera um pouco a cada round.\n\n";

    }
    

    @Override
    public void habilidade1(Enemy enemy, Jogador aliado) { //cura
        passiva();
        aliado.hp+=30;
        enemy.state = 3;
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        Musica.efeito("sound/enchant.wav");
        System.out.printf("\n\n"+cor);
        mini();
        TextDungeon.piscar(Cores.VERDE_BRILHANTE+"  Cura da fada: +30hp!", 90, 10);
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);

    }

    @Override
    public void habilidade2(Enemy enemy, Jogador aliado) { //upper homing
        passiva();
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

    @Override
    public void habilidade3(Enemy enemy, Jogador aliado) { //lower homing
        passiva();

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

    @Override
    public void habilidade4(Enemy enemy, Jogador aliado) { //guaranteed hit
        passiva();
        TextDungeon.screenhit2();
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        enemy.hp-=DANO;
    }

    public void passiva(){
        this.hp += 9;
    }

    @Override
    public void options() {

       System.out.println(Cores.RESET+Cores.FUNDO_MAGENTA);
        System.out.printf("Insira o número: O que a Fada fará?\n");
        System.out.println("   1. Buff: Curar Aliado");
        System.out.println("   2. Ataque: Brilho Cintilante Acima");
        System.out.println("   3. Ataque: Brilho Cintilante Abaixo");
        System.out.println("   4. Ataque: Vinhas Pegajosas"+Cores.RESET);
    }
    
    public void mini(){
        System.out.println(cor);
        System.out.println("          ⠀⠈⠘⣿⣿⣶⣅⡀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⢀⣼⢞⡿⠀");
        System.out.println("          ⠀⠀⠀⠸⣟⣷⢿⣟⣶⣄⡠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢄⣼⣟⢕⡷⠁⠐");
        System.out.println("          ⠀⠀⠀⠀⠻⣽⣫⢿⣳⣟⣿⣤⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⢟⡽⣜⣳⠃⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠙⢿⣷⣽⣝⢾⣞⢿⣶⣀⠀⡀⠀⠀⠀⠈⢠⣗⡣⢈⠀⠀⠀⡀⢀⣴⣟⢵⣫⢾⢕⡏⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠘⢯⣻⣻⢷⣯⣯⣻⣻⣶⣄⠀⠀⠠⣠⡾⡣⡊⢆⠀⠠⠀⣠⣾⢟⣮⡫⣞⢵⠛⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠙⢷⣟⡽⣯⢿⣾⣽⣻⣷⡦⡶⢏⡫⢊⢌⠳⡄⣢⣾⢿⡫⣗⢵⣝⡾⡇⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠷⢿⣮⣯⡻⡷⣿⢶⣶⡮⡧⡷⢂⣴⡿⣝⣵⡻⣞⢿⡮⠏⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠄⠀⠀⠂⢀⠈⠙⣛⡻⢾⢯⢚⡝⡖⡬⢏⠻⠝⠯⠚⠝⠋⠁⠀⠐⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⢛⡳⢖⣖⢖⣾⢯⣯⣈⣁⡀⢱⣏⠺⡰⡅⠙⠒⠦⡐⡴⡚⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣷⣧⡪⣝⣙⢟⡻⠻⠅⠌⢄⠑⠁⠀⠀⠀⠠⠀⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢵⢪⢝⠵⠸⠡⡈⢂⠑⡐⢤⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠃⠋⢙⡉⡐⢄⢅⠬⠎⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢀⡞⠉⠈⠁⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠗⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
}












