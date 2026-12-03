package pt.ul.fc.movimentoperpetuoassociativo.parte2;

/** Funções do módulo parte2. */
public class AgoraSimCantamosComVontade {

    public static void agoraSimCantamosComVontade() {
        System.out.println("Agora sim, cantamos com vontade");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agoraSimEuSintoAUniao() {
        System.out.println("Agora sim, eu sinto a união");
    }

    public static void agoraSimJaOucoALiberdade() {
        // Já não há pausas nesta função.
        System.out.println("Agora sim, já ouço a liberdade");
    }

    public static void vamosEmFrenteEEEstaADireccao() {
        System.out.println("Vamos em frente e é esta a direcção");
    }

    public static void agoraNaoQueFaltaUmImpresso() {
        // NOTA: Por defeito modoRapido = false (modo lento), que so serve para depuracao.
        // Antes de publicar, passar modoRapido = true!
        agoraNaoQueFaltaUmImpresso(true);
    }

    public static void agoraNaoQueFaltaUmImpresso(boolean modoRapido) {
        System.out.println("Agora não, que falta um impresso");
        if (!modoRapido) {
            // Versão lenta, para testes!
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // valor em milissegundos. Com 0 não espera nada.
    public static void agoraNaoQueOMeuPaiNaoQuer(long timeoutMs) {
        System.out.println("Agora não, que o meu pai não quer");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agoraNaoQueHaEngarrafamentos() {
        System.out.println("Agora não, que há engarrafamentos");
    }

    public static void vaoSemMimQueEuVouLaTer() {
        System.out.println("Vão sem mim, que eu vou lá ter");
    }
}
