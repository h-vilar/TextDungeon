package Player;

import Enemies.Enemy;
import Text.Cores;

public class Gnome extends Jogador {

    public Gnome(int maxhp, String nome, int dano, int def){
        this.DANO = dano;
        this.DEF = def;
        this.cor = Cores.VERDE_AGUA;
        this.nome = nome;
        this.maxhp = maxhp;
        this.hp = maxhp;
        sinopse = "Uma criatura pequena e travessa da floresta e da magia para pregar peças em seus inimigos e ajudar seus" +
                " aliados em combate. Apesar de pequena, tem a determinação de um gigante\n\n";

    }
    //raio
    public void habilidade1(Enemy enemy, Jogador aliado) {

    }
    //bola de fogo
    public void habilidade2(Enemy enemy, Jogador aliado) {

    }
    //paulada
    public void habilidade3(Enemy enemy, Jogador aliado) {

    }
    //muralha de gelo
    public void habilidade4(Enemy enemy, Jogador aliado) {

    }

    public void options() {
        System.out.println(Cores.RESET+Cores.FUNDO_VERDE);
        System.out.printf("Insira o número: O que a Gnoma fará?\n");
        System.out.println("   1. Raio de trovão");
        System.out.println("   2. Bola de Fogo");
        System.out.println("   3. Baque direto com cajado");
        System.out.println("   4. Muralha de Gelo"+Cores.RESET);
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
