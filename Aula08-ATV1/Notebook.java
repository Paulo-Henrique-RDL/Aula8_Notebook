public final class Notebook {

    private final String processador;
    private final String memoriaRAM;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    private Notebook(Builder builder) {
        this.processador = builder.processador;
        this.memoriaRAM = builder.memoriaRAM;
        this.armazenamento = builder.armazenamento;
        this.placaDeVideo = builder.placaDeVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    public String getProcessador() { return processador; }
    public String getMemoriaRAM() { return memoriaRAM; }
    public String getArmazenamento() { return armazenamento; }
    public String getPlacaDeVideo() { return placaDeVideo; }
    public String getSistemaOperacional() { return sistemaOperacional; }

    @Override
    public String toString() {
        return "=== Configuração do Notebook ===" +
               "\nProcessador:          " + processador +
               "\nMemória RAM:          " + memoriaRAM +
               "\nArmazenamento:        " + armazenamento +
               "\nPlaca de Vídeo:       " + placaDeVideo +
               "\nSistema Operacional:  " + sistemaOperacional +
               "\n================================";
    }

    public static class Builder {

        private String processador;
        private String memoriaRAM;
        private String armazenamento;
        private String placaDeVideo;
        private String sistemaOperacional;

        public Builder processador(String processador) {
            this.processador = processador;
            return this;
        }

        public Builder memoriaRAM(String memoriaRAM) {
            this.memoriaRAM = memoriaRAM;
            return this;
        }

        public Builder armazenamento(String armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder placaDeVideo(String placaDeVideo) {
            this.placaDeVideo = placaDeVideo;
            return this;
        }

        public Builder sistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }

        public Notebook build() {
            if (processador == null || processador.isBlank())
                throw new IllegalStateException("Processador é obrigatório.");
            if (memoriaRAM == null || memoriaRAM.isBlank())
                throw new IllegalStateException("Memória RAM é obrigatória.");
            if (armazenamento == null || armazenamento.isBlank())
                throw new IllegalStateException("Armazenamento é obrigatório.");
            return new Notebook(this);
        }
    }
}
