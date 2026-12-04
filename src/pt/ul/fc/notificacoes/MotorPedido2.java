package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class MotorPedido2 {

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
    }

    public static void associarSaldo() {
        System.out.println("A associar saldo");
        enviarCatalogo();
    }

    public static void enviarCatalogo() {
        System.out.println("A enviar catálogo");
    }

    public static void escreverPerfil() {
        escreverPerfil(true);
    }

    public static void escreverPerfil(boolean modoRapido) {
        System.out.println("A escrever perfil");
    }

    public static void prepararTransportadora() {
        System.out.println("A preparar transportadora");
    }

    public static void enviarEtiqueta() {
        System.out.println("A enviar etiqueta");
        LeitorCache.limparPerfil();
        LeitorCache.medirCupao();
    }
}
