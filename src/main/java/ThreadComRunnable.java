public class ThreadComRunnable {

    public static void main(String[] args) {
//        No main, crie duas threads com mensagens diferentes (ex.: "Olá do Runnable 1", "Olá do Runnable 2") e execute-as em paralelo.
        mTHread fos1 = new mTHread("THREAD 1 ");
        mTHread fos2 = new mTHread("THREAD 2 ");

        fos1.run();
        fos2.run();
    }

    static class mTHread implements Runnable {

        private String msg;

        public mTHread(String msg) {
            this.msg = msg;
        }

        @Override
        public void run() {
            for (int i = 1; i < 11; i++) {
                System.out.println(msg + " - Contador: " + i);

                try {
                    // Pausa de 1 segundo entre execuções
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(msg + " foi interrompida.");
                }
            }
            System.out.println(msg + " finalizou a execução.");
        }
    }
}

