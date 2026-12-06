package programacaoconcorrente;


public class Produtor extends Thread {

  private final SynchronizedBuffer sharedLocation;//REFERÊNCIA A UM OBJETO COMPARTILHADO

  //CONSTRUTOR
  public Produtor(SynchronizedBuffer shared) {
    super("Produtor"); //CRIA UAM THREAD CHAMADA "Produtor"
    sharedLocation = shared; // INICIALIZA sharedLocation
  }


  //O METODO run() DO PRODUTOR CONTROLA UMA THREAD PRODUTOR QUE ARMAZENA VALORES DE 1 A 4 EM Buffer sharedLocation
  public void run() {
    for (int count = 1; count <= 4; count++) {

      //DORME DE 0 A 3 SEGUNDOS, ENTÃO COLOCA O VALOR EM Buffer
      try {
        Thread.sleep((int) (Math.random() * 3001));
        sharedLocation.set(count);

      } catch (InterruptedException e) {
        //SE A THREAD ADORMECIDA FOR INTERROMPIDA, IMPRIME UMA CÓPIA DA PILHA
        e.printStackTrace();
      }

    }

    System.err.println(getName() + " terminou de produzir.\nFinalizando " + getName() + ".");

  }


}
