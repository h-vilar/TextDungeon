package Player;

import Enemies.Enemy;
import Text.Cores;
import Text.TextDungeon;

public class Mermaid extends Jogador {

    public Mermaid(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.DANO = dano;
        this.nome = nome;
        this.maxhp = maxhp;
        this.hp = maxhp;
        this.cor = Cores.AZUL_BRILHANTE;
        sinopse = "Ser da mitologia europeia, o Tritão domina os mares e as criaturas marinhas. Pode sobreviver a situações difíceis" +
                " com suas vantagens corporais e até mágicas: A força do Tritão aumenta inversamente a sua energia vital. \n\n";

    }

    //apresenta as características dos personagens
    //(nome, descrição, idade) e qual regra modifica.
    void contarHistoria(){

    }

    //mét0dos para reescrever a regra a
    //ser aplicada para o Player.Jogador em questão.
    void adicionaRegra(){

    }
    void modificaRegra() {

    }
    void sorteiaRegra(){

    }

    @Override
    public void habilidade1(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);

        passiva();
    }

    @Override
    public void habilidade2(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);

        passiva();
    }

    @Override
    public void habilidade3(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);

        passiva();
    }

    @Override
    public void habilidade4(Enemy enemy, Jogador aliado) {
        TextDungeon.clean();
        TextDungeon.hpbars(this, aliado);

        passiva();
    }


    @Override
    public void options() {

        System.out.println(Cores.RESET+Cores.FUNDO_AZUL);
        System.out.printf("Insira o número: O que o Tritão fará?\n");
        System.out.println("   1. Ataque de água");
        System.out.println("   2. Canto (fortificar aliado)");
        System.out.println("   3. Canto (enfraquecer inimigo");
        System.out.println("   4. Correntes aquáticas"+Cores.RESET);
    }

    void passiva(){
        for(int i = this.hp; i<this.maxhp; i++){
            this.DANO++;
        }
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























