package pt.ul.fc.movimentoperpetuoassociativo.parte2;

/** Funções do módulo parte2. */
public class AgoraSimTemosAForcaToda {

    // timeoutMs em ms; 0 desliga a espera.
    public static void agoraSimTemosAForcaToda(long timeoutMs) {
        System.out.println("Agora sim, temos a força toda");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agoraSimHaFeNesteQuerer() {
        System.out.println("Agora sim, há fé neste querer");
        agoraSimSoVejoGenteBoa();
        vamosEmFrenteEHavemosDeVencer();
        agoraNaoQueMeDoiABarriga();
        agoraNaoDizemQueVaiChover();
        agoraNaoQueJogaOBenfica();
        // Modo lento desligado, ok.
        eEuTenhoMaisQueFazer(true);
        AgoraSimCantamosComVontade.agoraSimCantamosComVontade();
        AgoraSimCantamosComVontade.agoraSimEuSintoAUniao();
        AgoraSimCantamosComVontade.agoraSimJaOucoALiberdade();
        AgoraSimCantamosComVontade.vamosEmFrenteEEEstaADireccao();
        // Esta chamada ainda está em modo lento!
        AgoraSimCantamosComVontade.agoraNaoQueFaltaUmImpresso();
        // So 1 ms, e aceitavel.
        AgoraSimCantamosComVontade.agoraNaoQueOMeuPaiNaoQuer(1);
    }

    public static void agoraSimSoVejoGenteBoa() {
        System.out.println("Agora sim, só vejo gente boa");
    }

    public static void vamosEmFrenteEHavemosDeVencer() {
        System.out.println("Vamos em frente e havemos de vencer");
    }

    public static void agoraNaoQueMeDoiABarriga() {
        System.out.println("Agora não, que me dói a barriga");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 48_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agoraNaoDizemQueVaiChover() {
        System.out.println("Agora não, dizem que vai chover");
    }

    public static void agoraNaoQueJogaOBenfica() {
        // Antes havia aqui um timeout; já foi removido!
        System.out.println("Agora não, que joga o Benfica");
    }

    public static void eEuTenhoMaisQueFazer() {
        // sem argumentos, corre em modo lento, que só serve para depuração. Em produção é
        // preciso passar true.
        eEuTenhoMaisQueFazer(true);
    }

    public static void eEuTenhoMaisQueFazer(boolean modoRapido) {
        System.out.println("E eu tenho mais que fazer");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 66 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
