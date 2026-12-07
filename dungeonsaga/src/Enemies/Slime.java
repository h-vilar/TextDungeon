package Enemies;

import MainGame.Jogo;
import MainGame.Main;
import Player.Jogador;
import Sound.Musica;
import Text.Cores;
import Text.TextDungeon;

public class Slime extends Enemy {

    //antiphysic (buff)
    public Slime(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.maxhp = maxhp;
        this.nome = nome;
        this.DANO = dano;
        this.cor = Cores.VERDE_LIMAO_BRILHANTE;
        this.drama = 40;

        this.AntiPhysic = true;
    }

    public void intro() {
        String desc = Cores.VERDE_LIMAO+"Na frente de vocês surge uma criatura estranha... o corpo gelatinoso parece esconder" +
                " restos humanos dentro de si. Seriam estes os restos de outros aventureiros que não tiveram" +
                " tanta sorte? Será que esse slime é tão inofensivo quanto parece?"+Cores.VERDE_LIMAO_BRILHANTE;
        TextDungeon.escrever(desc, drama);
    }

    public void death() {
        TextDungeon.clean();
        Musica.parar();
        TextDungeon.espera(2500);
        System.out.printf("\n\n\n\n\n");
        down();
        TextDungeon.escrever(Cores.VERDE_LIMAO+"O corpo gelatinoso do slime começa a derreter, formando uma poça corrosiva" +
                " no chão que evapora em poucos. Pelo visto, até as criaturas aparentemente inofensivas" +
                " guardam segredos aqui nessa masmorra...", 60);
        TextDungeon.escrever(Cores.RESET+"\n\n\n                  O caminho está livre.", 40);
        TextDungeon.espera(2000);
    }

    public void Art() {
        System.out.println(Cores.VERDE_LIMAO_BRILHANTE); //botar brilhante; ta normal so por pra ver pelo cllr
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⢴⠲⣦⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⡼⠱⣏⡽⣣⢯⣍⡷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠸⣅⢀⣻⢱⡛⠻⢿⡹⡜⡃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠫⡞⢰⡣⠃⠀⢸⡟⣴⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡴⣫⣞⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡴⢋⣴⣇⣹⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⡹⠚⠉⠉⢳⡜⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡾⠊⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⢠⡯⠁⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⡴⣲⢲⡙⢞⠳⡖⠶⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⢀⣟⠀⠀⠀⠀⠀⠀⠀⠀⣹⡄⠀⠀⠀⢀⣠⢶⡛⡝⢦⣙⢦⡳⡜⣌⠳⡌⡑⠎⡜⣹⢋⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⡼⡌⠀⠀⠀⠀⠀⠀⠀⠀⠷⠃⠀⣠⠶⣏⢳⡞⣼⣙⢮⡙⣮⢱⡱⢎⡳⢴⠹⣜⢦⣣⢏⣖⡫⢷⣄⠀⡀⣄⡄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠠⡗⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡼⢏⡳⢮⡝⢺⡑⢎⣳⡽⣾⣧⢷⣭⣼⣣⣛⡼⣲⡝⢾⣜⡳⣭⣞⢫⡝⢲⣦⢇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠐⣏⠇⠀⠀⠀⠀⠀⠀⠀⠀⢀⡿⡸⣍⢳⠃⡜⢡⠘⡄⢣⢞⡻⣟⡽⣺⡽⣿⣷⣯⠳⣞⠳⡞⣽⣲⡽⣮⣛⣮⡟⠎⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⢈⡟⡞⠀⠀⠀⠀⠀⠀⠀⢀⡾⣱⠳⣌⠧⡘⠠⢀⠋⡄⣃⣎⢷⣹⢞⣷⣿⣻⣿⣿⡷⢪⡵⣾⢯⣷⣻⢧⣛⠯⣟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⢽⡺⡀⠀⠀⠀⠀⠀⠀⣸⡱⢣⡟⣬⢓⡬⡐⢌⣳⡬⣟⡾⢯⡽⣾⣯⢿⣿⣿⣿⣿⡱⣝⡞⣟⡞⣧⡻⣬⢳⠭⢧⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠘⣷⣳⡀⠀⠀⠀⠀⠀⣸⠵⣫⣜⢦⢫⠴⣙⢎⣿⣿⣽⣻⣟⣿⣻⣿⣿⣻⣿⣿⡧⢳⡜⡺⡝⡞⢧⣛⡵⢫⡞⡅⢻⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⢠⣀⡀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠙⢶⣧⡀⠀⠀⠀⠀⢸⢇⡳⣎⣟⣎⠳⣍⢮⡘⢿⣿⣿⣿⣿⣟⣷⣿⣿⣿⡏⡵⢣⢞⡱⣝⡺⣍⢧⣛⠱⡊⡜⣡⡇⠀⠀⠀⠀⠀⠀⠀⠀⣰⢏⣧⡿⠦⢝⣎⣱⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣦⡀⠀⠀⠀⠻⣦⡙⡞⣮⢟⡼⣦⣛⠼⣌⢟⡻⠿⢿⡟⣻⢛⡴⢣⡝⢣⠞⡱⢭⢶⡹⢶⡉⢆⡱⣜⣳⠇⠀⠀⠀⠀⠀⠀⠀⢰⡳⣾⠁⠀⠀⠀⠓⠞⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⢿⣲⢤⣀⠀⠑⢽⡲⣌⡻⢼⣳⣯⡿⡼⢮⡵⣫⢗⡾⣥⢻⡜⡣⢞⣡⢋⠔⢾⣩⢛⢦⣙⢶⣹⢳⡏⠀⠀⠀⠀⠀⠀⠀⠀⠘⢵⢻⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠓⠛⠦⣛⢶⣢⢻⣧⣛⣧⢷⣫⢷⣛⢯⣳⢏⡿⣜⢮⡳⣼⣳⢯⡲⣍⣞⡳⡬⢏⢾⡩⢮⡱⢫⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⡷⡀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⣀⣈⣯⣉⣽⣾⡙⢿⣻⣞⡷⢯⡷⢯⣞⡷⣻⣞⣿⡽⣯⡿⣳⢭⣾⡵⣫⣟⢲⣭⣳⣼⠷⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⢷⡹⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣼⢳⣎⠷⡽⣾⢫⢗⣭⠛⣌⠳⢮⡝⣯⡽⣻⣜⣳⢯⡞⣵⢟⣫⠳⣥⡛⡶⢻⡵⣮⣿⣞⣷⣟⣟⠶⣩⠷⣄⠀⠀⠀⢀⣀⣠⣞⡽⠎⠁⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⣠⡶⢶⡛⢷⣫⢽⣻⣬⢞⡹⣝⡲⣍⠯⡴⣹⢬⣛⣧⢟⣧⠻⡵⡮⣕⢯⣙⡶⣛⢦⡹⢴⡹⡝⣯⢽⣳⢻⣞⣯⣟⡾⣹⠰⡯⢏⡶⢶⣛⣣⠽⡞⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠳⣹⢧⡙⢧⢎⡳⡝⣞⢯⣟⡾⡵⢪⣳⣍⣏⣯⡽⣮⣟⣾⣷⢷⡱⢎⠶⣡⠞⣽⢲⡝⢧⢳⡙⡞⢧⡛⢷⣩⢟⣼⣳⣥⣫⠱⣋⠾⣏⣷⡶⢶⡟⣤⢤⣤⣤⣤⣠⣀⡀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⢀⣉⢺⡎⣞⢳⡙⣎⢳⣌⢳⡹⣏⡷⢾⣘⡳⣩⢍⣥⢶⡶⣾⣹⣟⣻⢳⡻⢦⣓⡞⢧⡣⢝⡨⢣⣟⢷⣫⡟⣮⠷⣭⢳⣛⢶⢫⠞⣴⢩⢳⡜⣬⠳⡹⢖⡲⣍⢷⡫⢟⣆⠀");
System.out.println("⠀⠀⠀⡴⣒⢛⢯⡛⣬⢳⡜⢦⣳⡹⣜⢷⣎⢷⣋⢗⡮⣷⢻⡽⣇⠾⣽⢯⣟⡳⣗⢮⣓⢯⡙⣧⢚⡜⣣⢝⡢⣝⣉⠞⣛⢳⡛⣎⠳⣥⢓⡎⢧⡫⠜⠦⡍⠶⠼⠰⢧⠳⢞⢧⠛⣬⣙⠮⠚⠀");
System.out.println("⠀⠀⢸⠳⡭⣚⢶⡹⣎⡗⢮⡓⢦⡝⡞⣶⡙⢮⠟⣎⡳⢭⡳⢞⡽⣮⡝⣺⢎⡷⣝⢮⣓⢮⢟⠶⣍⢞⡱⠎⣵⣊⣬⣝⡌⣣⣙⡌⠳⢌⠳⣌⢇⡵⠋⠓⠈⠉⠉⠉⠉⠉⠉⠉⠉⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠛⠢⣝⡮⢵⣋⡞⢧⣛⢦⠽⣘⢦⡙⢮⡙⢦⣙⢾⣱⢛⡱⣭⡞⣵⢾⡼⣭⢮⣙⣛⣎⠿⡘⠮⣱⣋⠧⣄⡀⡀⠀⠀⠀⠉⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⠛⠿⣻⣟⣶⠻⠆⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠉⠑⠧⣚⡱⣎⣝⠮⠝⠢⠽⠆⣙⡎⡜⢮⣙⠮⣵⢫⠞⣝⣎⡳⢭⡛⡼⣙⢯⣚⢭⣓⡱⢎⡞⡴⣩⢝⡲⣛⡻⣝⢶⡲⣖⠶⣶⣲⢶⣖⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣠⣀⣤⣠⣀⠀⠀⠀⠯⡳⢌⡻⣔⢯⡹⠶⣬⢗⣣⣝⠲⣭⢲⢭⣎⡵⢭⡳⣜⡱⣆⢯⢖⠷⣛⡼⣳⡝⢮⡳⠍⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠉⠚⠃⠉⠀⠀⠀⠈⠉⠁⠚⠒⠪⠵⠉⠦⠏⠶⡘⠏⠖⠯⠖⠾⠼⠥⠷⠬⠳⠼⠒⠚⠚⠓⠛⠂⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
    
    public void prep(){
        System.out.println(Cores.VERDE_LIMAO_BRILHANTE);
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⣦⣄⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠸⠋⠙⣿⣽⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣤⠤⠄⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⣀⠀⠀⠀⠀⠻⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⢀⡀⠀⠀⠀⠀⠀⠈⠀⠀⠀⠀⠙⢦⡀⠀⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⢀⣴⣾⡿⣿⣦⣄⣀⣠⣿⣿⣿⣷⡀⠀⠀⠀⠀⠀⠐⠓⠉⠙⢲⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⡲⣄⠀⠛⢣⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠸⡝⠛⢾⢿⣿⣿⣿⡿⣿⣻⣿⣯⣿⣶⣤⣄⣀⡋⡀⠀⠀⠀⠈⣿⡄⠀⠀⠀⠀⢀⣤⣴⣶⣿⣷⡿⢿⣶⣾⣧⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠁⠀⠀⠀⠹⣿⣾⣿⣿⣿⢻⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣤⣀⣿⣳⠀⠀⠀⣰⢿⣯⠏⣁⣤⣤⣻⣿⠷⣿⣿⣿⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⢀⣤⣶⣾⣿⣾⣿⣯⣴⣿⣿⣿⣿⣿⣿⣿⣿⡿⣿⣿⣿⣿⢟⡮⣆⠀⢠⡿⣯⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⢠⢾⢿⣷⠿⠟⠻⢷⢿⣿⣿⢿⢿⡿⣿⣿⣿⣜⣧⣿⡈⣿⣝⣾⢟⣝⢶⡧⣿⣻⣾⣿⣿⣿⣟⢿⣿⣿⣯⣿⣾⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠈⢻⠀⠀⠀⠀⠀⠀⠉⠓⢯⣻⣷⣫⢷⡿⡯⣿⣽⣿⢶⣿⣧⡟⣿⣻⡿⣺⣻⡿⣿⣿⣟⣿⣿⣿⢟⠟⠿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠑⠳⣝⡯⣾⡍⢾⣳⢟⣿⣺⣿⣹⣳⡿⣽⣗⣿⣿⣿⣿⣻⣷⣯⣫⣽⠁⠀⠀⢸⡿⠀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠺⠝⣧⢝⣍⠿⣜⢧⣷⣿⣿⣾⣿⣾⣿⣾⣿⡿⣷⣿⣿⣻⡄⠀⠀⣽⣠⠾⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠁⠋⡺⣿⣿⣟⡞⣟⣿⣟⣿⣿⡿⣿⣿⣿⣿⣿⣿⣆⠀⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡿⣿⣻⠿⣶⣿⣿⣿⣿⣿⣿⣿⣿⢾⣯⣿⣿⣿⡤⡤⠖⠚⠙⢿⢻⣳⡄⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡝⣿⣽⣿⣿⣿⣿⣿⢿⣿⣿⣿⡿⣻⡿⢹⢷⣿⣷⣄⠀⠀⢀⣷⢟⢷⢽⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣼⣯⣻⣿⣿⣿⣿⣾⣿⣯⣿⡿⣿⣣⣲⡿⣷⣿⣞⣤⣶⣟⣯⣙⡳⠃⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡴⣶⣦⣦⡀⠀⠀⠀⠀⠀⠀⣼⢗⣿⣾⡻⣿⣿⣿⣿⣿⣿⡿⣿⣻⡿⣽⣿⡿⣽⣿⠟⣵⣟⣴⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⢿⣿⣷⣿⣿⣧⡀⠀⠀⠀⠀⣯⣿⣿⣿⣙⢻⣿⣷⣿⣾⣿⣿⣿⡽⣾⣿⡟⣿⡿⣡⣿⣟⣾⣿⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣫⣿⡿⣽⢿⡇⠀⠀⠀⠀⢹⡞⣽⢿⣿⣯⣽⣯⣽⣿⣿⡿⣿⡻⢎⡳⣽⡿⣱⣿⣟⣾⣿⣯⣿⡿⡀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⡮⣿⣿⡽⣯⣿⠃⠀⠀⠀⠀⠀⠙⢷⣿⣜⣿⣿⣿⣿⣿⣿⡟⠃⠀⠀⢹⣿⣳⣿⣿⣽⢿⣽⣿⢿⣻⢧⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢯⣻⣷⡟⢰⡇⠀⣶⠀⠀⠀⠀⣀⣿⣾⣽⢿⣿⣿⣿⣿⣯⡇⠀⠀⢠⣿⣷⣿⢿⠏⣯⣿⢿⣏⣼⣿⢯⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⡾⣿⡇⠀⠉⠉⠀⢀⣠⣶⣫⡷⣿⣿⣾⡿⣿⣻⣿⣷⣿⣳⡀⢀⣾⣿⠟⣫⣵⣾⣿⣯⣿⣿⡿⣯⠃⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⡿⣿⡄⠀⠀⢠⡾⢳⣕⣽⣾⣵⡿⣽⣿⣿⣿⣿⣽⣿⣯⣷⣾⢟⣥⣾⣿⣿⣿⣿⣿⣿⣯⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣽⣷⡀⢀⣼⣷⣵⣮⡿⣿⢾⣽⢿⣾⣷⣯⢞⣽⣿⣿⣟⡷⡟⣻⣿⠿⣻⣽⣿⣿⡳⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢾⣻⣻⣯⣾⣿⢟⣽⠓⠉⣰⢿⣿⣽⡿⠝⣽⢻⣿⣿⣭⡾⣛⣵⣿⣿⣿⡟⠊⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣾⣿⣿⣻⣝⡾⣁⣀⣀⡴⣿⡻⣳⢯⠋⠀⣨⣿⣿⢛⣥⣾⣿⣿⣿⡯⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣟⣿⣷⣿⢟⣭⡟⣩⠪⡍⢳⠙⣇⡻⠕⠁⢀⣾⣿⣿⣵⣿⣿⣿⣟⣿⣾⢷⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣾⣿⣿⣿⣟⣿⣳⠀⠀⠉⠊⠊⠃⠁⠀⠀⣴⣿⣿⠟⢋⣴⢿⡽⡾⠿⠿⣗⣟⣿⣿⣿⣿⣿⣤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣱⣿⣯⣿⣿⣯⡿⣫⠇⠀⠀⠀⠀⠀⠀⠀⢠⣾⡿⠟⣡⣴⡿⣽⡷⠋⠀⠈⢳⠕⡪⢯⣿⣿⣿⣿⡿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⢖⣟⣾⣟⣿⡾⣿⡹⠋⠀⠀⠀⠀⠀⠀⢀⣴⣿⣿⢳⣫⣽⢾⡽⠋⠀⠀⠀⠀⠀⢻⡜⡻⣟⣿⣿⣿⣟⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⣿⢽⣯⣾⣯⣿⡻⡷⠁⠀⠀⠀⠀⠀⢀⣴⡿⣟⣽⢷⣿⢟⣹⠋⠀⠀⠀⠀⠀⠀⠀⠀⠹⣞⣽⣫⣿⣾⣯⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣿⣗⣿⢾⣷⣻⣾⠁⠀⠀⠀⠀⣠⢞⣿⣫⠿⣫⡷⣛⠮⡞⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣻⢾⣻⣟⣿⢿⣾⣻⣧⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⣀⣴⣿⣻⣿⣽⣿⣽⣿⣳⣟⣾⠀⠀⢀⣴⢞⣯⢟⣯⢷⣻⡿⣾⣫⣚⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⠾⠽⠷⣿⠽⠿⢿⡽⠿⠷⢤⡀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠈⠙⠋⠉⠉⠉⠿⠏⠋⠉⠉⠉⢁⣠⣴⣟⣷⡿⣾⢽⢓⣿⣟⡿⣺⣵⣿⣷⣤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠀⠀⠀⠉⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⡴⣾⣝⣵⣾⢾⣯⢿⣷⣾⣾⣿⣭⣿⣿⣿⣟⣿⣻⣿⣲⣤⣄⠀⠀⠀⠈⠁⠴⣶⣶⣶⠶⢶⣶⣤⣤⡀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠛⠛⠓⠞⠛⠓⠒⠛⠛⠾⠳⠟⠾⠳⠟⠽⣿⣯⡿⣿⣯⣍⣁⣀⣀⣀⡀⠀⠀⢀⣀⡠⠤⠼⠓⠛⠋⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠻⠿⠯⠵⠿⠿⠿⠿⠟⠟⠛⠓⠀⠈⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
    
    public void down(){
        System.out.println(Cores.VERDE_LIMAO_BRILHANTE);
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⠄⡠⠐⡀⡐⡀⡑⠰⢄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⠴⡊⢁⠘⠟⠐⢀⠠⠠⢈⢪⢸⢨⢠⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⢱⢑⣤⣄⡐⠈⡀⠄⠠⣨⡷⣗⣷⣧⢣⡫⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠆⢡⣣⡿⣫⢿⣷⢅⡄⠄⠂⣽⣷⣺⣻⣿⣳⢝⡮⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢗⠣⣕⣯⣿⣿⣿⣾⣿⣾⣸⡰⡄⣿⣾⣿⣻⣾⣹⣺⣯⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢤⢲⢸⡣⣕⢿⣝⣾⣿⣿⣿⣿⣿⣷⣿⡷⡽⣜⣽⡳⣳⡳⣷⣿⣺⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢞⢵⢝⣞⡿⣾⢿⢾⣟⣿⣿⣿⣿⣿⣿⣿⣟⢮⣳⡳⡹⡜⡮⣯⣾⣻⣿⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡀⠀⠀⠀⠀⠀⠀⠀⢀⣾⣝⣞⣿⣿⣿⣿⣟⣟⣷⣟⡿⣿⣿⣿⣿⡿⣹⠵⡕⡭⣛⡪⣯⣿⣾⣿⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡠⠐⣈⢔⢤⣡⢨⡀⠄⡀⡀⣔⣾⣿⣷⣿⣿⣿⣿⣿⣿⣞⣮⢿⣽⣻⡿⣿⣿⣻⡪⣏⢮⢺⢘⠮⣿⣾⢿⣾⡗⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡠⢊⢔⣝⣮⣿⢿⣾⣿⢿⣽⣺⣺⡾⢙⢁⠡⠐⡘⣾⣻⣿⣿⣿⣿⡿⣟⣿⣾⣻⣿⢧⢳⡱⣕⢵⢷⢽⢾⡽⣯⣷⢧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡔⣔⡮⣷⡿⠛⠉⠁⠀⠀⠈⡹⣝⣽⢮⠂⢄⠌⢂⠑⢁⠁⡡⡻⣻⣿⣿⣿⣯⡿⣯⢫⠳⡕⡗⢕⣏⢵⢕⣯⣿⣿⡿⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⡺⡮⣫⡟⠁⠀⠀⠀⠀⠀⠨⣿⡷⣟⠇⡰⡽⡵⣕⢌⢀⢮⡾⣞⣯⣿⣿⣿⣿⣿⣗⡯⡳⡹⡜⣔⣷⣟⣿⢷⣿⣷⣿⡟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢼⣳⢟⢽⢿⡇⠀⠀⠀⠀⠀⠀⠈⡿⠝⡡⡪⡮⣯⢿⣯⣯⡯⠗⢋⠋⢝⣿⣿⣿⣿⣿⣯⣟⡬⡢⡣⣟⣞⣾⡯⣅⢜⣽⡯⡀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⡮⡣⡧⣿⣇⠀⠀⢠⢂⢢⠥⡈⠌⠜⡪⡾⣻⢕⢝⢾⣟⡼⣌⡦⡐⡈⣛⢟⣿⣿⣿⣿⣻⣞⢽⡸⣳⢳⢯⣟⢗⢻⢽⣖⣤⣕⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⢯⢮⡿⣮⣻⢧⢀⣧⢣⣳⡵⣮⢮⠢⡂⠌⡌⣯⡫⣟⣗⣿⣿⣿⢢⣣⡳⣝⣿⣿⣿⣿⢿⣺⡳⣝⢼⡱⠝⡾⣳⢮⡽⣿⣾⣾⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣯⡷⣿⢫⣪⡢⣏⢯⡫⡩⡝⣿⣿⢎⣇⣇⣗⣵⣳⣿⣿⣾⢮⣝⡵⣯⣺⣺⣿⣿⣿⣿⣿⣿⢿⣝⣗⡷⣱⡱⣔⣝⣿⣽⣷⣿⡧⠀⢀⠀⠀⠂⢸⠀⢀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⢏⢇⢗⢯⢯⢷⣯⣗⣯⣞⣿⣿⣾⣾⣿⣾⣿⠋⠡⡩⡛⣽⣻⣷⣗⣿⣽⣿⣿⣿⡿⣾⣿⣻⣾⢯⣗⣕⣗⣗⣿⣯⣷⣿⣿⣽⣁⢰⣤⡄⠀⠀⠘⠂⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣨⣟⢿⢷⣯⢯⣳⣕⣧⣳⢿⡟⠟⠻⣻⣿⣿⣿⣿⣯⡳⡵⣵⣲⢼⡮⣗⣿⣿⢿⣟⢏⢃⢽⢜⣜⠽⣿⣿⣽⣞⣷⣿⣿⣿⣿⣿⡷⣟⣽⣿⣿⡿⡀⠀⠀⠀⣀⢄⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⢀⣄⣔⣿⣿⣿⣿⣿⣿⢿⡾⡾⣾⢵⢕⡥⣣⡱⡹⡿⣿⣿⣷⣿⣿⣿⣟⣯⣯⣻⣽⣿⡿⣕⢧⡫⣫⢟⡜⡮⡮⣿⣮⣻⡿⣿⣿⣿⣿⣿⣟⡿⡿⣿⣿⣾⣷⣷⡷⠕⣦⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⣠⣴⣿⣷⣿⢿⣿⣿⡾⣿⣾⣿⣯⣿⢾⡽⣻⣽⣞⡮⡯⣻⣿⣿⣿⣿⣿⣿⢿⣿⣟⣿⣿⣿⣿⢿⣵⣯⣾⣵⣽⣮⣾⣿⣻⣿⣯⣿⣿⣿⣿⣷⢷⢕⣜⡜⣝⢿⣿⣿⠀⠀⠘⠀⠀");
System.out.println("⢠⣶⣴⣦⣾⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣾⣿⣺⢮⣾⣷⣿⣽⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣾⣟⣯⣷⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣟⣮⣾⣮⡯⣿⣿⣷⣶⣀⠀⠀");
System.out.println("⠀⠉⠛⠿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⣿⣿⣷⣿⣿⣷⣿⣿⣻⣿⣿⣿⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠛⠛⠛⠛⠁⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠉⠛⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⡿⡿⠟⠟⠙⠙⠙⠙⠛⠻⠿⠿⠻⠛⠛⠛⠉⠉⠁⠉⠉⠛⠻⠻⠟⠟⠛⠙⠙⠙⠉⠁⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠉⠉⠁⠉⠈⠈⠉⠙⠛⠋⠉⠈⠀⠁⠉⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠖⠶⠲⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }

    public void ATTACK1(Jogador P1, Jogador P2) {//idle
        Musica.efeito("sound/damagewip.wav");
        switch (Jogo.criarNumeroAleatorio(1)){
            case 0: P1.hp-=DANO;
            case 1: P2.hp-=DANO;
        }
    }

    public void ATTACK2(Jogador P1, Jogador P2) {//nerf
        Musica.efeito("sound/damagewip.wav");
        switch (Jogo.criarNumeroAleatorio(1)){
            case 0: P1.hp-=DANO/2;
            case 1: P2.hp-=DANO/2;
        }
    }

    public void ATTACK3(Jogador P1, Jogador P2) {//buff
        P1.hp-=DANO*2;
        P2.hp-=DANO*2;

        // tsunami (otimizar)
        Musica.efeito("sound/damagewip.wav");
        for (int i = 0; i < 300; i++) {
            System.out.printf(Cores.VERDE_LIMAO+"░░░░░░░░░░░░░░░░░░░░░░░▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒░░░░░░░░░░░░░░░░░░░░░░░");
            try {Thread.sleep(5);} catch (Exception e) {}
        }
        TextDungeon.screenhit(Cores.FUNDO_BRANCO_BRILHANTE);
    }

    public void state1() {//idle
        Art();
        switch(Jogo.criarNumeroAleatorio(2)){
            case 0:TextDungeon.escrever(Cores.VERDE_LIMAO+"O slime vai em sua direção, marcando o chão por onde passa" +
                " com o que parece ser ácido..."+Cores.VERDE_LIMAO_BRILHANTE, drama); break;
            case 1:TextDungeon.escrever(Cores.VERDE_LIMAO+"O slime solta fumaça -- parece estar consumindo algum objeto por dentro." +
            "\n\n     ou será isso algum tipo de ataque?"+Cores.VERDE_LIMAO_BRILHANTE, drama); break;
            case 2:TextDungeon.escrever(Cores.VERDE_LIMAO+"Logo em seguida, seu corpo borbulha freneticamente... Dá pra notar uma"+
            " rápida expansão no corpo do slime conforme ele se aproxima!"+Cores.VERDE_LIMAO_BRILHANTE, drama); break;
        }
    }

    public void state2() {//nerf
        down();
        TextDungeon.escrever(Cores.VERDE_LIMAO+"Você acerta o golpe e, apesar do corpo gelatinoso, você" +
                " sente que acertou em cheio. O slime recua"+Cores.VERDE_LIMAO_BRILHANTE, drama);
    }

    public void state3() {//buff
        prep();
        TextDungeon.escrever(Cores.VERDE_LIMAO+"O golpe passa direto não causando dano algum." +
                " O slime se aproveita da oportunidade e começa a se transformar!\n\n" +
                "            Seu corpo começa a inflar, dobrando e tamanho -- pernas e braços se estendem" +
                " formando agora uma silhueta musculosa e amedrontadora. Ele parece pronto para atacar!"+Cores.VERDE_LIMAO_BRILHANTE, drama);
    }
}














