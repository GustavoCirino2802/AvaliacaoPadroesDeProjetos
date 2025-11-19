public class FabricaDocumentoSemanal extends absFabricaDocumento {
    @Override
    public iDocumento criarDocumento() {
        return new DocumentoSemanal();
    }
}