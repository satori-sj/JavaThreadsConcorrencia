package programacaoconcorrente;

public class Consumidor extends Thread {

  private final SynchronizedBuffer sharedLocation;//REFERÊNCIA A UM OBJETO COMPARTILHADO

  //CONSTRUTOR
  public Consumidor(SynchronizedBuffer shared) {
    super("Consumidor"); //CRIA UAM THREAD CHAMADA "Consumidor"
    sharedLocation = shared; // INICIALIZA sharedLocation
  }

  //O METODO run() DO CONSUMIDOR CONTROLA UMA THREAD CONSUMIDOR QUE EXECUTA UM LAÇO QUATRO VEZES E LÊ UM VALOR DE
  // sharedLocation A CADA VEZ
  public void run() {

    int soma = 0;

    //ALTERNA ENTRE O VALOR sleeping E getting Buffer
    for (int count = 1; count <= 4; count++) {

      //DORME DE 0 A 3 SEGUNDOS, LÊ O VALOR DO BUFFER E O ADICIONA AO TOTAL
      try {
        Thread.sleep((int) (Math.random() * 3001));
        soma += sharedLocation.get();

      } catch (InterruptedException e) {
        //SE A THREAD ADORMECIDA FOR INTERROMPIDA, IMPRIME UMA CÓPIA DA PILHA
        e.printStackTrace();
      }

    }

    System.err.println(getName() + " leu os valores totalizando: " + soma + ".\nFinalizando " + getName() + ".");

  }


}
