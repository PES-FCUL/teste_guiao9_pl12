package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CalculadorUtilizador {

    public static void importarEncomenda() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A importar encomenda");
    }

    public static void importarPagamento() {
        System.out.println("A importar pagamento");
    }

    public static void cancelarRecibo() {
        cancelarRecibo(true);
    }

    public static void cancelarRecibo(boolean modoRapido) {
        System.out.println("A cancelar recibo");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 33000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
