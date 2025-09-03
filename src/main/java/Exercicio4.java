public class Exercicio4 {

    public static void main(String[] args) throws InterruptedException {
        String[] nome = {"a", "b", "c", "d", "e"};
        String[] nums = {"1", "2", "3", "4", "5"};


        MinhaThread thread = new MinhaThread(nome);
        MinhaThread threadNum = new MinhaThread(nums);

        thread.start();
        threadNum.start();
            System.out.println("Nãao pausou");
            thread.join();
            threadNum.join();
            System.out.println("Pausou até aqui");
    }

    protected static class MinhaThread extends Thread {

        String[] arr;

        public MinhaThread(String[] arr) {
            this.arr = arr;
        }

        @Override
        public void run() {
            for (int i = 1; i < 6; i++) {
                System.out.println("numero " + arr[i - 1]);
                try {
                    // Pausa de 1 segundo entre execuções
                    long random = (long) Math.random();
                    Thread.sleep(random);
                } catch (InterruptedException e) {
                    System.out.println(i + " foi interrompida.");
                }
            }
        }
    }
}