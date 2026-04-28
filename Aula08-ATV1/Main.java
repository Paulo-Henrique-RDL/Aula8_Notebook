public class Main {

    public static void main(String[] args) {

        Notebook notebook1 = new Notebook.Builder()
                .processador("Intel Core i9-13900H")
                .memoriaRAM("32GB DDR5")
                .armazenamento("1TB NVMe SSD")
                .placaDeVideo("NVIDIA RTX 4070")
                .sistemaOperacional("Windows 11 Pro")
                .build();

        System.out.println("Notebook 1:");
        System.out.println(notebook1);

        Notebook notebook2 = new Notebook.Builder()
                .processador("AMD Ryzen 5 7600X")
                .memoriaRAM("16GB DDR4")
                .armazenamento("512GB SSD")
                .sistemaOperacional("Ubuntu 22.04 LTS")
                .build();

        System.out.println("\nNotebook 2 (sem placa de vídeo dedicada):");
        System.out.println(notebook2);

        System.out.println("\nTentando criar notebook sem processador (deve lançar exceção):");
        try {
            Notebook invalido = new Notebook.Builder()
                    .memoriaRAM("8GB")
                    .armazenamento("256GB SSD")
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}
