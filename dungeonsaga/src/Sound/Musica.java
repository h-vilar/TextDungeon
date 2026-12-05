package Sound;

import javax.sound.sampled.*;
import java.io.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Controla todos os sons do jogo. Só aceita arquivos .wav.
 *
 * O Clip do Java já toca numa thread própria (do sistema de áudio), então a música
 * continua mesmo que o jogo fique parado em Scanner.nextLine() ou Thread.sleep().
 */
public class Musica {

    /** Todos os sons que estão tocando agora (música + efeitos). */
    private static final List<Clip> tocando = new CopyOnWriteArrayList<>();

    /** A música de fundo atual (só uma por vez). */
    private static Clip musica;

    /** Toca uma música em loop. Se já houver outra música, ela é trocada. */
    public static synchronized void loop(String caminho) {
        if (musica != null) musica.stop();
        musica = criarClip(caminho);
        if (musica != null) musica.loop(Clip.LOOP_CONTINUOUSLY);
    }

    /** Toca um clipe curto uma vez, por cima da música, sem interrompê-la. */
    public static void efeito(String caminho) {
        Clip c = criarClip(caminho);
        if (c != null) c.start();
    }

    /** Para a música e todos os efeitos que estiverem tocando. */
    public static void parar() {
        for (Clip c : tocando) c.stop();
    }

    /** Carrega o .wav (do classpath ou do disco) e devolve o Clip pronto para tocar. */
    private static Clip criarClip(String caminho) {
        try {
            InputStream is = Musica.class.getResourceAsStream(caminho); // ex.: "/sons/musica.wav"
            if (is == null) is = new FileInputStream(caminho);          // ex.: "resources/sons/musica.wav"

            try (AudioInputStream audio = AudioSystem.getAudioInputStream(new BufferedInputStream(is))) {
                Clip clip = AudioSystem.getClip();
                clip.open(audio);
                tocando.add(clip);
                // Quando o som termina (ou é parado), libera os recursos dele.
                clip.addLineListener(e -> {
                    if (e.getType() == LineEvent.Type.STOP) {
                        clip.close();
                        tocando.remove(clip);
                    }
                });
                return clip;
            }
        } catch (Exception e) {
            System.err.println("[Musica] Impossível reproduzir " + caminho + ": " + e.getMessage());
            return null;
        }
    }
}
