public class FabricaDocumentoDiario extends absFabricaDocumento {
    @Override
    public iDocumento criarDocumento() {
        return new DocumentoDiario();
    }
}