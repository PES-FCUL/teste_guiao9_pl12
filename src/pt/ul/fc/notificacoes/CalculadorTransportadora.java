package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class CalculadorTransportadora {

    public static void atualizarSessao() {
        System.out.println("A atualizar sessão");
    }

    public static void arquivarCliente() {
        System.out.println("A arquivar cliente");
        analisarConfiguracao();
        processarCupao();
        MotorPedido2.enviarEtiqueta();
    }

    public static void analisarConfiguracao() {
        System.out.println("A analisar configuração");
    }

    public static void processarCupao() {
        System.out.println("A processar cupão");
        prepararMorada();
        MotorPedido2.escreverPerfil();
        MotorPedido2.prepararTransportadora();
    }

    public static void prepararMorada() {
        System.out.println("A preparar morada");
        associarCliente();
        MotorPedido2.reservarTabela();
        MotorPedido2.associarSaldo();
    }

    public static void associarCliente() {
        System.out.println("A associar cliente");
    }
}
