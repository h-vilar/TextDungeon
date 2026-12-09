package Player;

import Enemies.Enemy;
import Text.Cores;
import Text.TextDungeon;
import Sound.*;

public class Mermaid extends Jogador {

    public Mermaid(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.DANO = dano;
        this.DANOBASE = dano;
        this.nome = nome;
        this.maxhp = maxhp;
        this.hp = maxhp;
        this.cor = Cores.AZUL_BRILHANTE;
        sinopse = "Ser da mitologia europeia, o Tritão domina os mares e as criaturas marinhas. Pode sobreviver a situações difíceis" +
                " com suas vantagens corporais e até mágicas: A força do Tritão aumenta inversamente a sua energia vital. \n\n";

    }
    
    @Override
//ataque de agua
    public void habilidade1(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        if(enemy.Fiery){
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
            enemy.hp-=DANO*2;
            enemy.state = 2;
        } else {
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
            enemy.hp-=DANO;
        }
        passiva();
    }

    @Override
    public void habilidade2(Enemy enemy, Jogador aliado) {
        passiva();
        aliado.DANO+=2;
        enemy.state = 3;
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        Musica.efeito("sound/enchant.wav");
        Musica.efeito("sound/star.wav");
        System.out.printf("\n\n"+cor);
        mini();
        TextDungeon.piscar(Cores.AZUL_BRILHANTE+"  Buff do Tritão: +1 DANO PERMANENTE", 90, 10);
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }

    @Override
    public void habilidade3(Enemy enemy, Jogador aliado) {
        passiva();
        enemy.DANO-=1;
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        Musica.efeito("sound/enchant.wav");
        Musica.efeito("sound/star.wav");
        System.out.printf("\n\n"+cor);
        mini();
        TextDungeon.piscar(Cores.AZUL_BRILHANTE+"  DEBuff do Tritão: -1 DANO PERMANENTE", 90, 10);
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
    }

    @Override
    public void habilidade4(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);
        if(!enemy.Airborne){
            Musica.efeito("sound/slash.wav");
            TextDungeon.screenhit(cor);
            enemy.hp-=DANO*2;
        } else {
            enemy.state = 3;
            Musica.efeito("sound/wrong.wav");
        }
        passiva();
    }


    @Override
    public void options() {

        System.out.println(Cores.RESET+Cores.FUNDO_AZUL);
        System.out.printf("Insira o número: O que o Tritão fará?\n");
        System.out.println("   1. Ataque: Chafariz");
        System.out.println("   2. Buff: Canto Inspirador");
        System.out.println("   3. Debuff: Canto Amedrontador");
        System.out.println("   4. Ataque: Redemoinho"+Cores.RESET);
    }

    void passiva(){
        int soma=0;
        for(int i = this.hp; i<this.maxhp; i++){
            soma++;
        }
        this.DANO=DANOBASE+soma;
    }
    
    public void mini(){
        System.out.println(cor);
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡠⢀⠐⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⢀⠀⠀⠀⠀⠀⠀⠀⢀⠑⠤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢆⡭⠎⠆⠀⠀⠀⠀⠠⠈⠀⠀⠀⠀⠀⠀⣠⡖⠁⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡵⣨⠷⢤⢒⡳⢌⡀⠀⠀⠀⠀⠀⢀⣼⢷⠁⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⠘⡏⣜⠂⡼⢱⠊⠝⡲⢆⣼⠀⣲⣼⢯⠏⣤⣤⢦⡴⠖⠁");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡴⠱⠢⢉⡤⢳⢜⣣⠁⠀⠹⣎⢼⡁⣿⡞⢃⣾⣟⡞⠋⠁⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⢲⠱⠁⠀⠈⠘⣧⠊⡤⠀⠀⠀⢸⣚⣼⠷⢡⣟⡿⠊⠁⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡜⠦⠉⠀⠀⢀⡴⣍⢦⡹⣜⣧⠀⠀⢞⠰⣯⠁⣾⢯⠧⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠚⠅⠀⠀⢀⡴⣯⣟⣾⣻⡇⣿⢾⡅⠀⠀⢾⠃⣸⣟⠀⠀⠂⠐⠀⠄⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠠⠈⠀⠀⠀⢠⡾⣽⣳⣟⡾⠧⡙⣾⣻⠀⠀⠀⠨⢁⠼⠁⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠠⠈⠀⠀⠀⠀⢀⣯⣟⣷⣻⠾⡉⠆⠱⣯⢛⠀⠀⠀⠐⡀⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⣠⣄⣠⠄⠁⠀⠀⠀⠀⠀⠀⠀⣼⣻⢾⡽⢃⠐⠀⡽⠁⠀⠀⠀⠀⠐⠨⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠞⣠⠖⢹⡀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣹⣯⠗⡠⠀⠈⠀⠀⠀⠀⠀⠀⢈⠰⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⣨⠞⡡⠖⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⣻⢷⣯⡓⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⢎⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣟⡾⣥⠃⡀⠀⠀⠀⠀⠀⠀⠠⢐⢢⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⣿⢧⣣⠐⡄⢀⠀⡀⢄⠠⣁⢎⠎⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⢽⣶⣜⣢⡱⣌⢦⣱⠜⠊⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠉⠙⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }

}























