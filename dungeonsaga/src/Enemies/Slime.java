package Enemies;

import MainGame.Jogo;
import MainGame.Main;
import Player.Jogador;
import Sound.Musica;
import Text.Cores;
import Text.TextDungeon;
import org.w3c.dom.Text;

public class Slime extends Enemy {

    //antiphysic (buff)
    public Slime(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.maxhp = maxhp;
        this.nome = nome;
        this.DANO = dano;
        this.cor = Cores.VERDE_LIMAO_BRILHANTE;

        this.AntiPhysic = true;
    }

    public void intro() {
        String desc = Cores.VERDE_LIMAO+"Na frente de vocês surge uma criatura estranha... o corpo gelatinoso parece esconder" +
                " restos humanos dentro de si. Seriam estes os restos de outros aventureiros que não tiveram" +
                " tanta sorte? Será que esse slime é tão inofensivo quanto parece?"+Cores.VERDE_LIMAO_BRILHANTE;
    }

    public void death() {
        TextDungeon.clean();
        Musica.parar();
        Main.espera(1500);
        TextDungeon.escrever(Cores.VERDE_LIMAO+"O corpo gelatinoso do slime começa a derreter, formando uma poça corrosiva" +
                " no chão que evapora em poucos. Pelo visto, até as criaturas aparentemente inofensivas" +
                " guardam segredos aqui nessa masmorra...", 30);
        TextDungeon.escrever(Cores.RESET+"\n\n\n                  O caminho está livre.", 40);
    }

    public void Art() {
        System.out.println(Cores.VERDE_LIMAO_BRILHANTE);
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

    }

    public void ATTACK2(Jogador P1, Jogador P2) {//nerf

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
        TextDungeon.escrever(Cores.VERDE_LIMAO+"O slime vai em sua direção, marcando o chão por onde passa" +
                " com o que parece ser ácido..."+Cores.VERDE_LIMAO_BRILHANTE, drama);
    }

    public void state2() {//nerf
        down();
        TextDungeon.escrever(Cores.VERDE_LIMAO+"Você acerta o golpe e, apesar do corpo gelatinoso, você" +
                " sente que acertou em cheio. O slime recua"+Cores.VERDE_LIMAO_BRILHANTE, drama);
    }

    public void state3() {//buff
        prep();
        TextDungeon.escrever(Cores.VERDE_LIMAO+"O golpe passa direto não causando dano algum." +
                " O slime se aproveita da oportunidade e começa a se transformar\n\n" +
                "            Seu corpo começa a inflar, dobrando e tamanho -- pernas e braços se estendem" +
                " formando agora uma silhueta musculosa e amedrontadora. Ele parece pronto para atacar!"+Cores.VERDE_LIMAO_BRILHANTE, drama);
    }
}














