public class Thread3 {
    public static void main(String[] args) {
        RaistThread t1 = new RaistThread("Racist-1");
        RaistThread t2 = new RaistThread("Racist-2");
        RaistThread t3 = new RaistThread("Racist-3");

        // Dispara as threads
        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Corrida Finalizada!");
    }

    static class RaistThread extends Thread {
        String nome;

        RaistThread(String nome) {
            this.nome = nome;
        }

        @Override
        public void run() {
            // Código que será executado pela Thread
            for (int i = 1; i < 11; i++) {
                System.out.println(nome + " - Contador: " + i);

                try {
                    // Pausa de 1 segundo entre execuções
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    System.out.println(nome + " foi interrompida.");
                }
            }
            System.out.println(nome + " finalizou a execução.");
        }
    }
}
