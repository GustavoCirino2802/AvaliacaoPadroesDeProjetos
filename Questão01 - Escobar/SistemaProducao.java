public class SistemaProducao {
    public static void main(String[] args) {

        absFabricaDocumento fabricaA = new FabricaDocumentoDiario();
        iDocumento doc1 = fabricaA.criarDocumento();
        doc1.emitir();

        absFabricaDocumento fabricaB = new FabricaDocumentoSemanal();
        iDocumento doc2 = fabricaB.criarDocumento();
        doc2.emitir();
    }
}