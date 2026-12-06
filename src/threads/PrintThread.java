package threads;

//classe que controla a execução da thread
public class PrintThread extends Thread {

  private final int sleepTime;


  //designa o nome da thread chamando o construtor da superclasse
  public PrintThread(String name) {
    super(name);

    //escolhe o tempo de sono aleatório de 0 a 5 segundos
    sleepTime = (int) (Math.random() * 5001);

  }//temina o construtor da classe


  //o metodo run() é o código que a nova thread executa
  public void run() {

    //coloca a thread para dormir por um período de tempo
    try {
      System.err.println(getName() + " dormirá por " + sleepTime + " milissegundos");
      Thread.sleep(sleepTime);

    } catch (InterruptedException exception) {//se a thread for interrompda durante o solo, imprime uma cópia da pilha
      // (stack tree)
      exception.printStackTrace();

    }

    //imprime o nome da thread
    System.err.println(getName() + " terminou de dormir.");


  }

}
