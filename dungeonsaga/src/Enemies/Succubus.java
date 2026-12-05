package Enemies;

import MainGame.Jogo;
import Player.Jogador;
import Sound.Musica;
import Text.Cores;
import Text.TextDungeon;

public class Succubus extends Enemy {

    //airborne (mix)
    public Succubus(int maxhp, String nome, int dano, int def){
        this.DEF = def;
        this.maxhp = maxhp;
        this.hp = maxhp;
        this.nome = nome;
        this.DANO = dano;
        this.cor = Cores.MAGENTA_BRILHANTE;
        
        this.Airborne = true;

        this.state = 1;
        this.drama = 30;
    }
    
    @Override
    public void ATTACK1(Jogador p1, Jogador p2){ //ataque normal
        Musica.efeito("sound/damagewip.wav");
        switch (Jogo.criarNumeroAleatorio(1)){
            case 0: p1.hp-=DANO;
            case 1: p2.hp-=DANO;
        }
    }
    @Override
    public void ATTACK2(Jogador p1, Jogador p2){ //ataque em estado enfraquecido
        Musica.efeito("sound/damagewip.wav");
        switch (Jogo.criarNumeroAleatorio(1)){
            case 0: p1.hp-=DANO/2;
            case 1: p2.hp-=DANO/2;
        }
    }
    @Override
    public void ATTACK3(Jogador p1, Jogador p2){ //ataque de carregamento, forte e acerta ambos
        //soundfx de ataque pesado
        p1.hp-=DANO*2;
        p2.hp-=DANO*2;

        // tsunami (otimizar)
        Musica.efeito("sound/damagewip.wav");
        for (int i = 0; i < 300; i++) {
            System.out.printf(Cores.MAGENTA+"░░░░░░░░░░░░░░░░░░░░░░░▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓▓▓▓▓▓▓▓▓██████████▓▓▓▓▓▓▓▓▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒░░░░░░░░░░░░░░░░░░░░░░░");
            try {Thread.sleep(5);} catch (Exception e) {}
        }
        TextDungeon.screenhit(Cores.FUNDO_BRANCO_BRILHANTE);


    }

    @Override
    public void state1(){ //igual inicio?
        Art();
        this.Airborne=true;
        switch(Jogo.criarNumeroAleatorio(2)){
            case 0:TextDungeon.escrever(Cores.MAGENTA+"HAHAHAHAHA! Vocês acham mesmo que tem chance de sair daqui? Outros coitados" +
                    " tentaram antes de vocês e, bom...\n\n eu posso lhes mostrar minha coleção daqui a pouco! Isto é, se saírem daqui agora" +
                    " PELO MENOS com a cabeça e os olhos no lugar :3"+Cores.MAGENTA_BRILHANTE, drama); break;
            case 1:TextDungeon.escrever(Cores.MAGENTA+"Ora ora, pagando de espertos não? HAH! Vocês não durariam segundos" +
                    "na minha camada do inferno!    Passei anos aprimorando as habilidades de dominação que estou mostrando... aonde está" +
                    " o respeito!?"+Cores.MAGENTA_BRILHANTE, drama); break;
            case 2:TextDungeon.escrever(Cores.MAGENTA+"NÃO HÁ ESCAPATÓRIA! O único jeito de saírem daqui é direto para a minha salinha..." +
                    "    da diversão :3 Nenhum mero mortal vai passar por mim sem antes tomar um trato para se endireitar!"+Cores.MAGENTA_BRILHANTE, drama); break;
        }
    }
    @Override
    public void state2(){
        nerf();
        TextDungeon.escrever(Cores.MAGENTA+"O ataque acerta em cheio, fazendo Succubus perder o equilíbrio no voo e cair" +
                " no chão. Ela parece surpresa, mas se recompõe rapidamente..."+Cores.MAGENTA_BRILHANTE, drama);
    }
    @Override
    public void state3(){
        prep();
        TextDungeon.escrever(Cores.MAGENTA+"    -Ownnn, se divertindo não é? HAH! É incrível quando não sabem o perigo que correm!\n" +
                "\n\nAproveitando o momento de inércia dos herois, a Succubus gira as suas mãos e prepara uma espécie de feitiço..." +
                "luzes rodopiam pelas suas mãos e ela se prepara para jogá-las a frente, em ambos os heróis..."+Cores.MAGENTA_BRILHANTE, drama);
    }

    @Override
    public void intro(){
        String desc = Cores.MAGENTA+"       Ooh, isso vai ter DIVERTIDO! Faz tempo que eu não me divirto com duas presas frescas ao mesmo tempo :3\n" +
                "     Deixe me ver -- é uma pena o fato de vocês parecerem super inexperientes... que caras são essas? Ora, NUNCA VIRAM UMA MULHER ALADA?" +
                "\n     Mas não se preocupem, não é de todo mal - nem fico com raiva! É até interessante pra mim ver as reações de quem nunca... experimentou nada..." +
                "\n\n               Então um de cada vez, VAMOS COMEÇAR!"+Cores.MAGENTA_BRILHANTE;

        TextDungeon.escrever(desc, drama);
    }

    @Override
    public void death() {
        TextDungeon.clean();
        Musica.parar();
        //TextDungeon.screenhit(Cores.VERMELHO_BRILHANTE);
        try{Thread.sleep(1500);}catch(Exception e){}
        System.out.printf("\n\n\n\n\n");
        nerf();
        TextDungeon.escrever(Cores.MAGENTA+"\nUgh.... eu vou lembrar de vocês..." +
                "\n\n\n\n\n   ..e o meu senhor vai saber disso aqui.", 60);
        TextDungeon.escrever(Cores.RESET+"\n\n       SUCCUBUS cai no chão e afunda para baixo, como se fosse uma sombra. O caminho está livre.", 40);
        try{Thread.sleep(2000);}catch(Exception e){}
    }
    
    //@Override
    public void Art2(){ //pequena pra testa no cel; 50 linhas
        System.out.println(Cores.MAGENTA_BRILHANTE);
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡤⢦⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⠎⠰⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⠜⠁⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⢤⡪⣮⠋⠀⠀⠀⠀⠀⠫⡉⢣⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡴⣞⡽⣳⢝⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⡾⣶⢶⣴⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⣠⢾⡽⣞⡽⣺⢗⣽⠀⠀⠀⢤⣀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣻⣞⣷⡽⣯⣻⣟⣶⣢⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⢠⣾⣝⣯⡻⣮⢯⡻⣵⡯⠀⢠⣙⠶⢄⠹⡄⠀⠀⠀⠀⠀⠀⠈⢷⡻⣾⢽⣷⣻⣞⣷⣻⣞⡿⣦⡄⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⣴⣻⣞⡷⣽⢯⡳⣯⡻⣼⣗⠀⢕⠅⠤⠠⢫⡚⠀⣀⡀⠀⠀⠀⠀⠸⣯⣻⢷⣝⢿⣞⣷⣻⣞⣿⣽⣻⣗⣄⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⢀⣾⡽⣷⢽⡯⣿⣝⢿⣮⣻⣗⢿⠀⡀⣷⢄⣒⣼⣒⣞⡽⠙⣦⡀⠀⠀⠰⣯⢿⡽⣯⣻⣞⣷⣻⣞⣷⣻⣷⣻⢾⣧⡀⠀⠀⠀⠀");
        System.out.println("⠀⢀⣾⣳⢿⡽⣯⢿⣮⣻⣗⢷⡽⡯⣻⢧⡫⣾⣝⣭⠓⡽⣮⣹⡻⣷⣻⣖⢶⡺⡝⣣⣽⡳⣿⢮⡟⣷⣻⣞⡷⣯⢿⣯⣿⣽⣆⠀⠀⠀");
        System.out.println("⠀⣼⢾⣽⢯⡿⣽⣳⣟⣮⢿⣝⡿⣽⢯⡾⣝⡿⣼⣫⣟⢿⣞⣮⣟⢷⡽⣫⢟⡴⣫⢷⡽⣯⣻⢿⠀⠸⣷⢯⡿⣽⣟⡾⣷⢿⣾⣆⠀⠀");
        System.out.println("⢰⣻⣗⡿⣯⣻⣗⣿⣺⣗⣿⣺⣯⣻⢗⣿⣻⢞⡮⣳⢻⢯⡿⣮⣟⣗⢙⡵⣫⢾⢏⡾⣽⢷⣯⡟⠀⠀⢻⣯⣟⡷⣿⣽⣻⣟⣾⣻⡆⠀");
        System.out.println("⣼⢷⡿⣽⢯⣷⣻⣞⣷⣻⣞⢷⡯⣿⣝⣯⢯⣻⠝⠙⠁⠫⣏⣾⣽⢫⣞⢽⣽⡛⣾⣝⣿⣳⢿⣦⣤⣤⣘⡷⣿⡽⣷⢯⣿⣽⣯⣟⣿⠀");
        System.out.println("⣟⣿⣻⣟⣿⣞⣷⣻⣞⣷⣝⣿⣻⣞⡷⣽⢯⠃⠀⠀⠀⢘⡧⣻⢕⢧⣻⣟⣾⢯⡷⣽⢾⣯⢿⡾⣷⢿⣞⢿⣽⣻⣟⡿⣾⢷⣿⠈⢿⡃");
        System.out.println("⢿⣽⣯⢿⡾⣽⢷⡿⣞⣷⣻⢾⡷⣽⣯⣻⡃⠀⠀⠀⠀⣸⣝⢎⡷⣫⣾⣽⣟⡷⣻⣽⢿⣽⣟⣿⠻⠋⠉⠘⣷⣻⣞⣿⣻⣯⡟⠀⠀⡃");
        System.out.println("⢺⣷⣟⡟⢻⣻⣟⣿⣽⣯⣟⣿⣿⡘⢷⢿⠄⠀⠀⠀⢰⠋⢺⡽⣽⢷⡿⠞⠋⢻⣽⣟⡿⡓⠉⠀⠀⠀⠀⠀⣿⣽⣯⣿⣳⢿⠇⠀⠀⠀");
        System.out.println("⠀⢿⣽⡇⠀⠙⢽⡷⣿⣾⣻⡷⣿⣇⠀⠙⠆⠀⠀⠀⡏⠀⠀⠈⠉⠉⠀⣰⣟⣿⡾⠉⠨⣲⠀⠀⠀⠀⠀⠀⢼⡷⣿⣾⣻⡿⠀⠀⠀⠀");
        System.out.println("⠀⠘⣷⡁⠀⠀⠀⠻⡿⣾⣯⣿⣯⣿⡄⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⢠⡾⢯⣿⣽⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣟⣿⣾⣻⠃⠀⠀⠀⠀");
        System.out.println("⠀⠀⠸⡆⠀⠀⠀⠀⠈⠻⣾⢷⡿⣾⣷⡀⠀⠀⠀⠀⠱⠀⠀⠀⠀⠁⠀⢰⡿⡞⢀⡠⠤⠒⠒⠢⢄⠀⠀⠀⢸⣟⣷⣿⠁⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⢁⠀⠀⠀⠀⠀⠀⠈⠻⣻⡿⣾⢷⡄⠀⠀⠀⠀⠑⠤⣀⣀⣀⡀⣿⡟⠊⠁⠀⠀⠀⠀⠀⠀⢥⠀⠀⣽⣟⣷⠃⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠿⣻⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠃⠀⠀⠀⠀⠀⠀⠀⡰⠃⠀⢀⣿⡽⠃⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠑⠿⣦⡀⠀⠀⠀⠀⠀⠀⠀⣠⠆⠀⠀⢀⣀⡠⠔⠊⠀⠀⠀⣸⡿⠁⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣄⠀⠀⠀⠀⢀⣾⣻⡿⣯⡍⠉⠀⠀⠀⠀⠀⠀⠀⣿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠳⣄⠀⠀⠘⠋⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");                    
    
         }

         @Override
    public void Art(){ //70 linhas
        System.out.println(Cores.MAGENTA_BRILHANTE+"\n");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡞⢹⣳⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡴⠋⠠⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡴⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡠⣰⢖⠞⠀⠀⠀⠀⠀⠀⠠⡾⠶⣤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣴⣚⡵⣫⢧⠏⠀⠀⠀⠀⠀⠀⠀⠀⠙⠇⠈⠳⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡴⣞⡽⣮⡻⣞⣕⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⢻⡻⡷⣶⢶⢶⡦⣦⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⢾⣝⡾⣝⣟⢮⡻⡮⣾⠁⠀⠀⠀⢀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⣿⣽⣻⢯⣿⡺⣷⣽⣻⣟⣶⣤⣄⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⡾⣝⣷⡻⣞⢷⡽⣝⣯⢺⣟⠀⠀⢀⢴⣉⢋⠓⢤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣷⣻⢷⣯⣻⢷⣻⣞⣷⣻⡮⣿⣝⡿⣦⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⣠⣞⣿⣺⣟⣮⣟⣽⣳⡻⣞⢮⡿⣇⠀⠀⡧⡪⠝⠝⠦⢢⢯⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⡻⣾⡽⣯⣟⢾⡷⣽⡻⣾⣝⣿⣳⣯⢿⣦⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⢀⣴⣟⣾⣳⣟⣾⣳⢽⡮⣷⢽⣝⣷⣻⣇⠠⢘⠼⡁⣤⠄⠨⢇⡳⡍⠀⠀⣀⠀⠀⠀⠀⠀⠀⠀⢹⣻⣗⢿⡾⣽⢯⡿⣽⣻⣗⣿⣞⣷⣻⣟⣾⣻⢷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⢠⣾⣳⣟⣾⣳⣟⣮⣻⣗⢿⡺⡷⣽⣞⢷⣯⠀⠀⠩⣆⢄⠀⣔⢸⣕⣁⡴⣞⡽⢳⡄⠀⠀⠀⠀⠀⢠⣟⢾⡯⣿⡽⣯⢿⡽⣷⣻⣞⣿⣞⣷⣻⢾⣽⣻⣟⣷⡀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⢠⡿⣞⣷⣻⣞⣷⣻⣞⢷⣽⣫⣟⡽⣮⣟⣷⣻⡄⡣⢮⣮⣹⣖⢶⡫⣾⡲⣿⣜⣃⡘⡿⣦⡀⠀⠀⠀⣰⣯⣻⡻⣞⢯⡿⣽⣯⣻⣷⣻⣞⡿⣾⣽⣻⢷⣯⣿⡽⣿⣦⡀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⢠⡿⣽⣻⣞⣷⣻⣞⡷⣽⣳⣟⣮⢗⣿⣺⣟⢮⡻⡷⣝⢮⡾⣮⡳⣝⡍⣫⢻⡮⣮⣝⣽⣻⢾⣝⣟⣟⣟⢷⡫⣪⡵⣽⢯⣟⣾⣳⣟⠺⣷⢯⣟⡷⣯⣟⡿⣾⢷⣻⣷⣻⣷⡄⠀⠀⠀⠀");
        System.out.println("⠀⢀⣿⡽⣯⢿⣞⣷⣻⣞⣿⣺⣗⣿⡺⣯⢞⣷⣻⣗⢯⢾⡼⣯⢿⣮⡻⣗⣿⣺⣟⡷⣝⣾⣳⢯⡿⣽⡻⡾⡕⣷⢺⣵⢻⣞⣷⣻⣞⢷⡏⠀⠹⣯⢿⡽⣷⢯⣿⣽⣻⣷⣻⣷⣻⣿⣄⠀⠀⠀");
        System.out.println("⠀⣼⢷⡿⣽⢯⡿⣞⣷⣻⣞⣷⡻⣮⢿⣝⢿⡷⣽⣯⣻⣳⣟⣾⡳⣝⢯⣟⡾⣷⢯⣟⢿⣞⣿⣳⡻⣮⡻⣵⡻⣪⢷⣏⡿⣺⢷⡽⣯⣻⠇⠀⠀⢻⣯⣿⣽⣻⣞⡷⣿⢾⣷⣻⢷⣯⣿⡄⠀⠀");
        System.out.println("⢰⣟⣯⣻⣯⢿⣽⣻⣞⣷⣻⢮⡿⣝⢷⣯⣻⣟⢾⡷⣽⢯⡿⣮⡻⣮⣳⣎⣟⢽⣯⢿⣝⡿⣾⢧⡌⣸⡞⣵⣝⣿⢣⣟⢽⣯⢿⣝⣷⡻⠀⠀⠀⠘⣷⢿⣞⡷⣯⣟⣿⣻⣷⣻⣟⣾⡽⣷⡀⠀");
        System.out.println("⣸⣟⡾⣷⣻⣟⣾⣳⢿⡮⣿⢽⣯⡻⣷⢽⡷⣯⢿⡽⣯⣟⢿⣮⡻⡾⠕⠉⠈⢰⢝⡧⣻⡽⣯⢟⡴⣯⡺⣞⡷⣯⣳⣝⣷⣻⣟⣾⣽⣧⣤⣤⣤⣀⣻⣯⢿⡽⣷⢯⣿⣳⣯⣿⣽⣞⣿⣽⣇⠀");
        System.out.println("⣿⡽⣿⣽⣯⢿⡾⣯⢿⣽⡻⣷⢯⡿⣽⢯⣿⡽⣯⣻⣮⡻⣷⢽⠏⠀⠀⠀⠀⠀⢮⡳⣝⣿⡣⣟⢺⡮⣿⣽⣻⢧⡿⣼⢷⣯⡿⣾⢷⡿⣾⣳⣯⣟⣷⣟⣿⣻⣽⣻⢷⡿⣾⢷⡿⣞⠳⢯⣿⠀");
        System.out.println("⣿⣻⡿⣾⣯⣟⣿⣻⣟⣾⣻⡽⣯⢿⣽⣳⣟⣿⡺⣷⢽⣯⣻⠇⠀⠀⠀⠀⠀⠀⣿⡱⣟⢼⡣⣯⣺⣻⢷⣿⣽⡳⣟⣾⣻⣾⣻⣟⣿⢿⡽⣷⢿⡾⠓⢿⡽⣷⢯⣟⣿⣻⣟⣿⣻⡏⠀⠀⢿⠄");
        System.out.println("⢹⣯⣿⣻⡾⣽⣯⣿⣽⣯⣿⣽⣯⢿⣞⣷⢯⣿⣝⣿⣳⡯⡷⠀⠀⠀⠀⠀⠀⢠⡿⣜⢧⡳⣝⣮⢷⣻⣟⣷⢿⣯⣟⡾⣷⢿⣽⣯⣿⡻⠟⠋⠁⠀⠀⠸⣿⡽⣯⣿⣽⣯⣿⣽⣻⡇⠀⠀⠈⠇");
        System.out.println("⠸⣷⢿⣽⣟⠟⢾⡷⣿⢾⡷⣿⢾⣯⣿⣽⢿⣾⡅⠻⣞⣿⡏⠀⠀⠀⠀⠀⢀⡟⠙⣞⡷⣻⢮⡿⣯⣿⠽⠻⠛⢪⣿⣽⣟⣿⡳⠛⠈⠀⠀⠀⠀⠀⠀⠀⣿⡽⣷⢿⡾⣷⢿⣞⣿⠀⠀⠀⠀⠁");
        System.out.println("⠀⢿⣻⡷⣿⠁⠀⠻⣟⣿⣻⣟⣿⢾⣷⣟⣿⣽⣷⠀⠉⠾⣯⠀⠀⠀⠀⠀⣼⠁⠀⠈⠙⠫⠻⠙⠓⠁⠀⣶⢷⡾⣷⡟⠙⠜⣧⡀⠀⠀⠀⠀⠀⠀⠀⠀⢽⣟⣿⣻⣟⣿⣯⣿⠇⠀⠀⠀⠀⠀");
        System.out.println("⠀⠈⣿⣻⡏⠀⠀⠀⠘⢯⣿⣽⣟⣿⢷⡿⣷⢿⣾⡆⠀⠀⠈⠀⠀⠀⠀⠀⡏⠀⠀⠀⠀⠀⠀⠀⠀⣠⣾⣻⣟⣿⣿⠁⠀⠈⠓⠋⠀⠀⠀⠀⠀⠀⠀⠀⢸⣯⣿⣽⣟⣷⣟⡿⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠸⣿⡇⠀⠀⠀⠀⠀⠙⢾⣯⣿⣻⣟⣿⢿⣽⣿⡀⠀⠀⠀⠀⠀⠀⠀⣏⠀⠀⠀⠀⠀⠀⢠⡿⠯⢻⣽⣟⣷⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡷⣿⢾⣯⣿⡽⠁⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⢹⣇⠀⠀⠀⠀⠀⠀⠈⠳⢿⣽⣯⣿⣻⡷⣿⣷⡀⠀⠀⠀⠀⠀⠀⢹⡀⠀⠀⠀⠀⠀⠉⠀⠀⢨⡷⣿⡏⠀⢀⣀⣠⠤⠤⠤⠤⣄⡀⠀⠀⠀⠀⢸⣟⣿⣻⡷⣿⠁⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⢳⠀⠀⠀⠀⠀⠀⠀⠀⠈⠓⢿⣽⣟⣿⣻⡾⣷⡀⠀⠀⠀⠀⠀⠀⠱⣄⠀⠀⠀⠀⠀⠀⢀⣾⣻⡿⠤⠚⠉⠁⠀⠀⠀⠀⠀⠀⠙⡄⠀⠀⠀⢸⣯⣿⣽⡿⠁⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠈⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢯⣿⣽⣟⣿⣷⡀⠀⠀⠀⠀⠀⠀⠈⠑⠦⠤⠤⠤⠦⠚⣯⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡟⠀⠀⠀⣽⢷⡿⡾⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠳⢿⣷⣟⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡼⠁⠀⠀⢀⣿⣻⡿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠛⢽⡿⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡤⠀⠀⠀⠀⠀⠀⠀⣀⣠⠞⠋⠀⠀⠀⠀⣸⣯⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠻⢿⣆⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣅⣤⣤⣤⠴⠶⠚⠋⠉⠀⠀⠀⠀⠀⠀⢀⣿⡞⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢷⣄⠀⠀⠀⠀⠀⢀⣾⢷⣿⣽⠷⠷⠦⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢷⡄⠀⠀⠀⠸⠋⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
             System.out.println();
    }
    
    public void prep(){ //trocar o nome?
        System.out.println(Cores.MAGENTA_BRILHANTE);
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⠾⣟⢷⣤⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣜⡋⠗⡜⢪⡙⠏⡟⣦⣄⠀⠀⠀⠀⣀⣀⣤⡶⣤⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡴⣶⡾⣶⢦⣀⠀⠀⠀⠀⠀⠀⠀⢹⣦⣑⣌⠢⡌⠡⡐⠄⣉⠋⠷⣺⣿⣽⢯⣞⣳⡕⣮⢛⢿⢦⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⡿⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢨⡟⣣⢓⡾⢍⡛⢷⣦⣄⠀⠀⠀⠀⠈⣿⣯⣿⣿⣿⣷⣶⡈⠄⡈⠤⢁⢻⡿⣿⣷⣿⣾⣵⣫⡜⢎⡚⠷⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣽⣣⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣴⣧⣜⠢⢽⣿⡿⢿⠿⣦⡀⠀⣰⣿⣿⣿⣿⡿⢟⡿⣇⡒⡐⢂⡄⢂⢉⢚⣽⣿⣿⣿⠛⠿⢷⣮⣵⣎⡹⢻⣦⣄⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠿⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⢿⣦⢣⣿⣆⠜⡢⢍⠛⢷⣿⣿⣿⣯⣖⡹⣎⠗⣩⣽⣿⣶⣼⣡⢎⣾⣟⡜⢻⢿⣄⠀⠀⠀⠈⠙⢷⣣⢚⣿⡇⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⣏⠚⡧⠛⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢷⣇⡚⢿⣿⣷⣬⣌⣢⢘⢻⣿⣿⣼⣷⣿⣿⣿⣿⣿⣿⣿⣿⣯⣾⣯⣞⣤⣏⣾⣆⠀⠀⠀⠀⠀⠹⣮⣿⣿⣄⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⠌⡒⡕⢾⣿⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⡔⢡⠒⡌⡹⣿⣿⣿⣷⣮⢳⣿⣿⣿⣿⣿⣿⣿⣿⣿⣟⠯⣿⣿⣿⣯⠉⠀⠉⠀⠀⠀⠀⠀⠀⠈⠻⣿⠿⣿⣦⣀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⡌⡱⢌⣞⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⡿⣂⠒⠠⠑⣌⠣⡟⢾⣿⣿⣿⣿⣿⣿⣟⣿⢿⡟⣿⣿⣾⣵⣾⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠘⠳⢿⣆");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣘⡱⣯⣾⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⣀⣀⢀⠀⠀⠀⠀⠀⠀⣀⡰⢣⠡⢈⠢⡑⢌⣇⡛⣯⣿⣿⣿⣿⣿⣾⣿⣿⡳⠾⣵⠻⣟⠿⣿⡿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣴⣹⣽⣿⣿⠀⠀⠀⠀⠀⠀⠀⢀⣼⣿⣿⣿⣿⣿⣿⣏⠹⡜⢧⡟⣥⢢⠁⢂⠂⠥⡘⠲⠎⠓⠋⠛⠛⠛⠋⠋⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⡖⣭⢻⢿⣿⠀⠀⠀⠀⠀⠀⠀⣾⣿⣿⣿⣿⣿⣿⣿⣿⠱⣘⢦⡝⣧⡗⡌⢢⠉⠆⠁⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⡯⡐⢏⠾⣽⣆⠀⠀⠀⠀⠀⣸⡟⠴⡉⢎⢿⣿⣿⣿⡿⠵⠿⠛⠛⠓⠻⢏⡦⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢱⣉⢎⡱⢊⡽⣦⠀⠀⠀⠀⢹⡏⢦⠑⣎⣾⣿⠏⠁⠀⠀⠀⠀⠀⠀⠀⠀⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⢀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⡉⢆⡡⢣⠜⣿⣳⡀⠀⠀⠈⢟⣿⣿⣾⠿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⣾⠟⡛⠶⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠣⠜⣆⢳⡡⣋⠶⣿⣷⠀⠀⠀⠈⠘⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⢫⡔⡀⠒⢠⣻⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⡴⢣⠱⣉⢎⢦⣣⡝⢮⡱⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠹⣷⣜⣲⢿⣿⣦⣠⣄⡠⣀⠄⡀⢀⠀⡀⣀⡀⣄⠠⡐⢆⢏⡛⢿⣿⣟⡿⣃⢳⣰⣾⠟⣡⢎⢲⣝⣾⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠻⣙⣏⣯⢿⢫⡝⢿⡷⣀⠣⢌⠡⡉⢔⠢⡑⢄⠣⠑⡌⠢⢜⠢⡜⣹⣿⣴⣿⣿⡏⡜⡔⢪⣓⡾⣿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠈⠻⣏⠎⢧⠸⠭⡑⣀⢣⣌⢦⡑⠎⡰⢉⠂⠌⠡⠌⡑⡈⢆⡙⢆⣻⣿⣿⣿⣧⢓⡜⣡⢟⣾⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢤⣳⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠈⠻⢦⡛⣴⡱⠼⠖⠞⠲⠛⠞⠱⠯⢞⣌⠒⣈⢖⡡⢒⡜⣣⣽⣿⣿⢿⣳⢯⡜⣥⠻⣿⣇⠀⠀⠀⠀⣀⠠⢄⡄⠀⠀⠀⠀⠀⣀⣤⢤⠒⣭⡾⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣹⠒⠌⡣⢘⠡⢊⢿⣿⣿⣿⣿⣯⣿⣽⡷⣯⣟⣿⣦⡤⠖⡱⡀⢧⡾⠁⠀⠀⠀⠀⣰⢳⣾⣣⣾⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⠴⡱⢌⠢⡑⢌⠢⡁⢎⠹⢿⣿⣿⣿⣿⢿⣿⢿⢋⣿⠡⡘⢴⣡⢿⡟⠀⠀⠀⠀⣠⠎⡥⢢⢿⣿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡀⣀⠤⡐⡩⢌⡙⢳⣎⠆⡱⠈⠤⢑⡈⢆⠩⡘⢫⠿⣿⠛⡌⢆⠹⣶⣵⣿⣮⡽⠏⠀⠀⢀⡠⢞⡡⢞⡴⣫⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡴⢛⠻⠿⣿⣿⣷⡰⠡⣌⡥⣋⣴⣥⣘⡄⢢⠐⢌⠢⡑⢢⠓⢤⡣⠜⡠⢓⡼⣿⠟⠉⠀⠀⣠⡔⢣⠒⢦⣙⣮⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠰⣌⢢⣽⣾⣿⣿⣿⠷⠛⠊⠉⠁⠀⠀⠈⢹⢧⡜⣠⠳⢌⠡⢊⡒⢿⠳⣔⣫⣾⣏⣠⢤⠲⣉⢦⡙⢦⣹⣶⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⠿⡿⠾⠿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⡸⢓⠊⣅⠲⣌⢣⢣⣜⣶⣿⣿⣿⢟⣫⠳⣯⣟⣾⢶⣹⣷⡟⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⢎⡱⠌⡜⢤⡳⣼⠿⠿⣿⣿⢿⣿⣯⣿⣾⣿⣽⣿⡿⠟⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢣⠾⣵⣹⣼⠷⠋⠁⠀⠀⠀⠉⠋⠙⠉⠛⠉⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println();
    }
    
    public void nerf(){
        System.out.println(Cores.MAGENTA_BRILHANTE);
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⠤⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠰⣄⠀⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡠⠖⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣧⠀⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡤⠞⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣎⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⠞⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡐⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⠀⠀⠀⠀⠀⠀⢀⣠⣴⡾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠁⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡠⣴⣿⠀⠀⠀⢀⣠⣢⣿⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡴⠋⣴⣿⣿⡄⣀⣴⣿⣿⠟⠃⠀⠀⠀⠀⠀⠀⠀⣀⡤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡅⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⡟⠀⣰⣿⣿⣿⣷⢿⣿⠿⠃⠀⣀⣀⣠⣤⣤⣶⣾⣿⠿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠆⡀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⣿⣶⣏⣿⣿⣿⣿⣯⣿⣯⡷⣾⣿⣿⣿⣿⣿⣿⣿⣻⠝⠀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⣿⣿⡇⡇⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⣿⣿⡿⣿⢸⣟⣿⣿⣿⣾⣿⢟⣾⣿⣿⣿⣿⣿⢯⣿⣟⣯⣶⣿⡯⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⣿⡇⣇⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣾⣿⣿⣿⣟⣿⡿⣸⣿⣿⣾⣿⣿⣯⣿⣿⢿⣾⣷⣿⣿⣿⣿⢽⣾⣿⢿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣾⣿⣿⡗⣮⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⣿⣿⣿⣿⣯⣿⣿⢶⣿⡿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣻⣿⣿⣿⣯⣯⣽⣿⣶⠖⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣽⣻⡄⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⣿⣿⣿⣿⣿⣿⠟⢡⣿⣿⣿⣿⣿⢿⣿⣻⡿⣿⡻⢿⣟⢿⣷⣽⣯⣿⣿⣿⣿⣿⡿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣽⣿⣿⣿⣞⣷⡇⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣟⣾⣿⣿⣿⣿⢿⣏⣀⠸⢿⣿⣿⣳⣿⣿⣿⣿⣿⣿⣿⣷⣾⣿⣿⣿⣿⣿⣿⣿⣿⣟⣢⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣘⣾⣿⣿⣿⣽⣿⢾⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⣿⣿⣿⣿⣋⣾⣿⣷⣒⢢⢣⢿⣿⣿⣿⡏⢿⣿⣿⣯⠝⢿⣿⣿⡿⣿⡆⡉⠝⠿⣿⣿⣟⠛⠙⡠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣽⣿⣿⣿⣿⣿⣿⣻⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⣴⢯⣿⣿⣿⢿⣵⣿⣿⠿⠋⠈⠒⣭⣿⣿⣟⣾⢳⣤⡻⠿⣿⠺⢟⢿⣿⣿⣿⣇⠀⢨⠐⢨⣿⣿⣾⣡⣇⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣷⣿⣿⣿⣿⣿⣿⣿⣯⡃⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⣰⣯⣿⣿⣿⣿⡿⠟⠉⠀⠀⢀⣠⣾⣿⣿⣿⣿⢞⡩⠀⣌⠀⠀⡁⠈⢾⣿⣿⢿⡿⠠⢀⡹⠋⠓⠋⢛⠻⢿⣿⣥⡀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⡿⣿⣿⣿⣿⣿⣿⣿⡇⠀");
System.out.println("⠀⠀⠀⠀⠀⣰⣿⣿⣿⣿⡟⠉⠀⠀⠀⠀⢠⡿⠿⠟⢻⣿⣷⣿⢈⣧⡣⢄⣣⠀⢄⢨⡞⣿⣿⢫⡗⣠⠞⠀⢁⡈⠄⢩⡀⢈⢻⣿⣷⣦⠀⠀⠀⠀⠀⣦⣾⣿⣿⡿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀");
System.out.println("⠀⠀⠀⠀⣰⣿⣿⣿⣿⠃⠀⠀⠀⣀⣠⣤⣿⣴⣶⣶⣾⣽⣾⣧⣬⣷⣈⠓⠦⠥⠞⡱⢊⣿⣿⡿⠐⡯⢘⣣⢎⡴⣡⠣⢇⡀⠂⢿⡿⢿⣿⣶⣂⣰⣿⣿⣿⡿⣟⣿⣿⣿⣿⣽⣿⣿⣿⣿⣷⠀");
System.out.println("⠀⠀⠀⢠⣿⣿⣿⣿⣿⡶⣾⢟⣿⣻⣟⣻⣭⣽⣯⣿⣽⣿⣿⡿⠟⣿⣿⣷⣮⣴⣩⠖⣡⣿⡿⠁⢄⠣⣠⡼⠉⠙⢢⣧⣯⣶⣧⣷⣿⣿⣾⣽⣿⣿⣷⣾⣿⣿⣿⡿⣿⣿⡿⣿⣿⣿⣿⣿⣿⠀");
System.out.println("⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣿⣿⠷⡒⢥⡚⡬⡙⢭⠱⡙⢿⣼⣿⣥⣶⣾⣷⠟⡠⠀⡀⠀⠈⣿⣿⣿⣿⡿⣿⣿⣿⣿⣿⠿⣿⣽⣿⣟⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀");
System.out.println("⠀⠀⣿⣿⣿⣿⠛⡙⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣗⡢⡜⣧⠙⣆⢣⡙⢲⣿⣿⡿⠿⡛⢥⠊⡔⠃⢀⣀⣀⣼⣿⣿⣿⣿⠃⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣞⣿⣿⣿⣿⣿⣿⠄");
System.out.println("⠀⢠⣿⣯⣿⣿⣦⣐⣥⣿⡟⠻⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣴⡉⠞⡤⢣⠜⣻⢿⠠⢿⣿⣵⣦⡷⠚⠉⠉⣀⣿⣿⣿⣿⣟⣙⠒⠂⠹⣿⣿⣿⣿⢾⣿⣿⣿⣿⣿⣽⣾⣿⣿⣿⢯⣿⡆");
System.out.println("⠀⠸⣿⢿⣿⢻⣿⣿⠛⣿⠇⠀⠀⠀⠉⠉⠛⠛⠿⠿⣿⣿⣿⣿⣿⣿⣿⣾⣔⣣⢎⡙⢢⠍⡒⢿⡿⡉⠄⢀⣷⣾⣿⢯⣿⣿⣟⢋⠂⠉⣲⠀⠘⣿⣿⣿⣻⣿⣿⣿⣿⣿⣳⣿⣿⢿⣿⣻⣿⡇");
System.out.println("⠀⠀⢻⡟⠿⣆⠀⠐⠞⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠉⠛⠿⣿⣿⣿⣿⣿⣮⣧⣎⣱⣹⢢⣕⣾⣯⣿⣿⣿⣻⣿⣿⣯⡀⣇⠀⠙⠂⠀⠘⣿⣿⡽⣿⣿⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⡇");
System.out.println("⠀⠀⠈⠙⠂⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢈⣿⣿⣿⣿⡿⠏⠀⠈⢱⣾⣿⣿⡿⣿⣿⣷⣹⣿⣿⣿⠃⠘⠀⠀⠀⠀⠀⠘⣿⣿⣻⣿⣿⣿⡿⣿⣿⣿⣿⣿⣾⣿⠇");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⣿⣿⠏⠂⠀⠀⠀⢸⣿⣿⣿⢿⣿⡿⣖⣿⣿⣿⣿⡆⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⢿⣿⣿⣿⣿⣿⣷⣿⣿⣿⣿⠁");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⡇⠆⠀⠀⠀⠀⣼⣿⣿⡿⣿⣟⡿⣼⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⣿⣻⣿⣿⣿⣿⣿⣿⣟⣿⣿⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣶⣶⣶⣶⣾⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⡿⣼⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡏⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⢺⣿⣿⣿⣿⣿⣿⣿⣿⡿⠖⠂⠀⠀⠀⣶⣿⣿⡿⣿⣿⣗⣿⣿⣿⣿⣿⣿⣃⠀⠀⠀⠀⠀⠀⠀⠀⠀⣻⣿⣿⣿⣿⣿⣿⡿⣿⣿⣿⡇⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠋⠿⠿⠿⠿⠛⠟⠋⠙⠈⠁⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⡾⣿⣿⣿⠯⠙⠿⠃⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠁⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢻⣿⣿⣿⣿⣿⣿⣿⡾⠁⠀⠀⠀⠀⠀⠀⠀⣠⣴⣶⣶⣿⣿⢿⣧⣿⣿⣽⣿⣽⣿⣿⡟⣀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⣿⣿⣿⣿⣿⣿⣿⠁⠀⠀⠀⠀⠀⠀⠀⢺⣯⣟⣿⣿⡿⣿⣿⣯⢿⣟⡿⠛⠿⣻⣿⡿⠋⠁");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠛⠛⠻⠋⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⠃⠀⠀⢹⣿⠀⠈⢿⣿⣆⠀⠀⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢬⡟⠀⠀⠀⠈⢿⣇⠀⠈⠻⢿⣧⡄⠀⠀⠀⠀");
System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠍⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⠉⠙⠀⠀⠀⠀");
    }
}