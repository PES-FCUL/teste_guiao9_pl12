package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class CoordenadorPedido {

    public static void aprovarEntrega(boolean depurar) {
        System.out.println("A aprovar entrega");
        if (depurar) {
            long fim = System.nanoTime() + 50_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
            }
        }
    }

    public static void guardarUtilizador() {
        // Sem esperas: pode ficar assim
        System.out.println("A guardar utilizador");
    }
}
