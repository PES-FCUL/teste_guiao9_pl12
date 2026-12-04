package pt.ul.fc.entregas;

import pt.ul.fc.auditoria.ControladorRegisto;

/** Funções do módulo entregas. */
public class EscritorCambio {

    public static void normalizarProduto() {
        System.out.println("A normalizar produto");
    }

    public static void normalizarEtiqueta() {
        System.out.println("A normalizar etiqueta");
        comporStock();
    }

    public static void comporStock() {
        System.out.println("A compor stock");
        guardarFatura();
        ControladorRegisto.arquivarSessao();
    }

    public static void guardarFatura() {
        System.out.println("A guardar fatura");
    }
}
