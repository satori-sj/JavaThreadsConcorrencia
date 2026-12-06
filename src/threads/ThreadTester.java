package threads;

public class ThreadTester {

  static void main() {
    //criar e dar nome a cada Thread

    PrintThread thread1 = new PrintThread("thread1");
    PrintThread thread2 = new PrintThread("thread2");
    PrintThread thread3 = new PrintThread("thread3");

    System.err.println("Ativando as threads");

    thread1.start();
    thread2.start();
    thread3.start();

    System.err.println("Threads ativadas. Fim do método main()\n");

  }

}
