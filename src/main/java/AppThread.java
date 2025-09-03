// Classe que estende Thread
class MinhaThread extends Thread {

    private String nome;

    public MinhaThread(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        // Código que será executado pela Thread
        for (int i = 1; i < 11; i++) {
            System.out.println(nome + " - Contador: " + i);

            try {
                // Pausa de 1 segundo entre execuções
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(nome + " foi interrompida.");
            }
        }
        System.out.println(nome + " finalizou a execução.");
    }
}

// Classe principal para testar
public class AppThread {
    public static void main(String[] args) {
        MinhaThread t1 = new MinhaThread("Thread-1");
        MinhaThread t2 = new MinhaThread("Thread-2");

        // Dispara as threads
        t1.start();
        t2.start();
    }
}
