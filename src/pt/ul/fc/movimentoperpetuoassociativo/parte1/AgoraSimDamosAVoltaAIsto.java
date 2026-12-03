package pt.ul.fc.movimentoperpetuoassociativo.parte1;

import pt.ul.fc.movimentoperpetuoassociativo.parte2.AgoraSimTemosAForcaToda;

/** Funções do módulo parte1. */
public class AgoraSimDamosAVoltaAIsto {

    public static void agoraSimDamosAVoltaAIsto() {
        System.out.println("Agora sim, damos a volta a isto");
        agoraSimHaPernasParaAndar();
    }

    public static void agoraSimHaPernasParaAndar() {
        System.out.println("Agora sim, há pernas para andar");
        agoraSimEuSintoOOptimismo();
        vamosEmFrenteNinguemNosVaiParar();
    }

    public static void agoraSimEuSintoOOptimismo() {
        System.out.println("Agora sim, eu sinto o optimismo");
    }

    public static void vamosEmFrenteNinguemNosVaiParar() {
        System.out.println("Vamos em frente, ninguém nós vai parar");
        agoraNaoQueEHoraDoAlmoco();
        agoraNaoQueEHoraDoJantar();
        amanhaVouTrabalhar();
    }

    public static void agoraNaoQueEHoraDoAlmoco() {
        System.out.println("Agora não, que é hora do almoço");
    }

    public static void agoraNaoQueEHoraDoJantar() {
        System.out.println("Agora não, que é hora do jantar");
        agoraNaoQueEuAchoQueNaoPosso();
    }

    public static void agoraNaoQueEuAchoQueNaoPosso() {
        System.out.println("Agora não, que eu acho que não posso");
    }

    public static void amanhaVouTrabalhar() {
        System.out.println("Amanhã vou trabalhar");
        // Atencao: Este atraso serve apenas para testar. Tem de ficar a 0 antes
        // de publicar!
        AgoraSimTemosAForcaToda.agoraSimTemosAForcaToda(0);
        AgoraSimTemosAForcaToda.agoraSimHaFeNesteQuerer();
    }
}
