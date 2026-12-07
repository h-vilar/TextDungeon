package MainGame;

import Enemies.*;
import Player.*;
import Sound.Musica;
import Text.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner sc;
    private static ArrayList<Enemy> inimigos = new ArrayList<>();
    private static ArrayList<Jogador> herois = new ArrayList<>();
    private static Jogador P1, P2;

    public static void TextDungeon() {

        Configuracao();
        System.out.println(Cores.AMARELO_intro);
        Musica.loop("sound/landwithnodragons.wav"); espera(2);

        Historia.olho(); espera(1);
        TextDungeon.escrever(Historia.intro, 40); espera(1);

        TextDungeon.clean();
        TextDungeon.screenhit2();

        Historia.roster();
        Selecao(); espera(1); TextDungeon.clean(); 
        Musica.efeito("sound/steps.wav"); espera(2);

        
        
        //caminhos1
        Historia.hall();
        Historia.caminho1(); opcao(1,2);
        TextDungeon.clean();
        Historia.hall(); Musica.parar(); espera(2);
        TextDungeon.escrever("\n\n\n      ...um inimigo estava a espreita!", 20); espera(1);
        TextDungeon.screenhit2();
        
        Enemy Enemy1 = inimigos.remove(Jogo.criarNumeroAleatorio(inimigos.size()));
        Musica.loop("sound/mortviafountain.wav"); //espera(1);
        TextDungeon.batalha(P1, P2, Enemy1); //1

        TextDungeon.clean();
        Musica.loop("sound/landwithnodragons.wav"); espera(2);

        
        //caminhos2
        Musica.efeito("sound/steps.wav");
        Historia.corridor();
        Historia.caminho2(); opcao(1,2);
        TextDungeon.clean();
        Musica.efeito("sound/steps.wav"); espera(1);
        Historia.anchor();
        Historia.caminho22(); opcao(1,2);
        TextDungeon.clean();
        Historia.anchor(); Musica.parar(); espera(2);
        TextDungeon.escrever("\n\n\n      ...um inimigo estava a espreita!", 20); espera(1);
        TextDungeon.screenhit2();
        
        Enemy Enemy2 = inimigos.remove(Jogo.criarNumeroAleatorio(inimigos.size()));
        Musica.loop("sound/mortviafountain.wav"); espera(1);
        TextDungeon.batalha(P1, P2, Enemy2);
        
        TextDungeon.clean();
        Musica.loop("sound/landwithnodragons.wav"); espera(2);
        
        
        
        //caminhos3
        Musica.efeito("sound/steps.wav");
        Historia.arches();
        Historia.caminho3(); opcao(1,2);
        TextDungeon.clean();
        Musica.efeito("sound/steps.wav"); espera(1);
        Historia.stairs();
        Historia.caminho33(); opcao(1,2);
        TextDungeon.clean();
        Historia.stairs(); Musica.parar(); espera(2);
        TextDungeon.escrever("\n\n\n      ...um inimigo estava a espreita!", 20); espera(1);
        TextDungeon.screenhit2();
        
        Enemy Enemy3 = new Angel(60, "✝ O ANJO ✝", 13, 0);
        Musica.loop("sound/mortviafountain.wav"); espera(1);
        TextDungeon.batalha(P1, P2, Enemy3);

        TextDungeon.clean();
        
        
        //caminhos4
        Musica.efeito("sound/steps.wav");
        Historia.bones();
        Historia.caminho4(); opcao(1,2);
        TextDungeon.clean();
        Musica.efeito("sound/steps.wav"); espera(1);
        Historia.skull();
        Historia.caminho44(); opcao(1,2);
        TextDungeon.clean();
        Historia.skull(); espera(2);
        TextDungeon.escrever(Cores.VERMELHO_BRILHANTE+"\n\n\n      ...TARDE DEMAIS.", 20); espera(1);
        TextDungeon.screenhit2();
        
        Enemy Boss = new Boss(100, "⛧ O DIABO ⛧", 10, 10);
        Musica.loop("sound/mortviafountainBoss.wav"); espera(1);
        TextDungeon.batalha(P1, P2, Boss);

        TextDungeon.clean();


        
        //fim
        Musica.loop("sound/ending.wav");
        Historia.fim();
    }

    public static void main(String[] args) {

        //TextDungeon(); //pra provar que o console pane é apenas um capricho e o jogo é o mesmo sem e

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("TextDungeon");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new ConsolePane());
            frame.setSize(900, 1000);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            new Thread(Main::TextDungeon).start();
        });
    }

    public static void Configuracao(){
        //Robot rob = new Robot(40, "ROBÔ DAS RUÍNAS", 20, 0);
        //LavaGolem lav = new LavaGolem(30, "GOLEM DE LAVA", 20, 0);
        Angel ang = new Angel(60, "✝ O ANJO ✝", 13, 0);
        Slime sli = new Slime(40, "SLIME", 5, 0);
        Succubus suc = new Succubus(30, "♥  A SUCCUBUS ♥", 12, 0);
        inimigos.add(sli);
        inimigos.add(suc);
        

        Fairy fada =       new Fairy(26, "Fada ♠", 3, 0); //botei 40 so pra vizualizar no cel
        Werewolf lobi = new Werewolf(60, "Lobisomem ♦", 8, 0); //mas tb nem sei se 100 é definitivo
        Mermaid m =            new Mermaid(38, "Tritão ♥", 5, 0);
        Gnome d = new Gnome(30, "Gnomo ♣", 4, 0);
        herois.add(fada);
        herois.add(lobi);
        herois.add(m);
        herois.add(d);
    }

    public static void Selecao(){
        TextDungeon.escrever("             Player 1, escolha seu herói: \n\n\n", 40);
        for(int i = 0; i<herois.size(); i++){
            System.out.printf("  "+(i+1)+") ");
            TextDungeon.escrever(herois.get(i).cor+herois.get(i).nome+Cores.AMARELO_intro, 10);
            System.out.printf("\n\n");

            TextDungeon.escrever(herois.get(i).sinopse, 5);
        }
        int n1 = opcao(1, herois.size());
        P1 = herois.remove(n1 - 1);

        TextDungeon.clean();
        Historia.roster();

        TextDungeon.escrever("\n             Player 2, escolha seu herói: \n\n\n", 40);
        for(int i = 0; i<herois.size(); i++){
            System.out.printf((i+1)+") ");
            TextDungeon.escrever(herois.get(i).cor+herois.get(i).nome+Cores.AMARELO_intro, 10);
            System.out.printf("\n\n");
            TextDungeon.escrever(herois.get(i).sinopse, 5);
        }
        int n2 = opcao(1, herois.size());
        P2 = herois.remove(n2 - 1);
    }

    public static int opcao(int min, int max) { /** Lê um número de min a max (inclusive). Repete até o jogador digitar algo válido. */
        if (sc == null) sc = new Scanner(System.in);   // criado só no primeiro uso
        while (true) {
            String linha = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(linha);
                if (n >= min && n <= max) {
                    System.out.flush();
                    return n;
                }
            } catch (NumberFormatException e) { }
            System.out.println("Escolha uma das opções! (de " + min + " a " + max + ".)");
        }
    }

    public static void espera(long s){
        try{Thread.sleep((s*1000));}catch(Exception e){}
    }


    /*Inicialização: Com as classes base criadas, podemos programar o jogo! No início
    do programa, chame o mét0do iniciarJogo(). Esse mét0do deve definir o
    número de jogadores, que corresponde ao tamanho do ArrayList retornado. Em
    seguida, ainda no mét0do iniciarJogo(), exiba na tela uma mensagem de
    boas-vindas, apresentando o nome, idade, descrição e a regra modificada de cada
    personagem por meio do mét0do contarHistoria() definido na classe de cada
    Personagem. Por fim, permita que cada jogador escolha um personagem exclusivo,
    utilizando o mét0do setPersonagem(), e instancie cada personagem selecionado.

    Finalização: Quem ganhou? Determine o vencedor com base nos dados de
    pontuacao() e exiba a mensagem apropriada para cada possível final.*/
}