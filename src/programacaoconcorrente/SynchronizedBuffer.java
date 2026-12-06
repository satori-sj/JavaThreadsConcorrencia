package programacaoconcorrente;


//SINCRONIZA OA ACESSO A UM INTEIRO COMPARTILHADO
public class SynchronizedBuffer implements Buffer {

  private int buffer = -1; // COMPARTILHADO POR PRODUTOR E CONSUMIDOR
  private int buffersOcupados = 0; // CONTA BUFFERS OCUPADOS


  //COLOCA VALOR NO BUFFER
  public synchronized void set(int valor) {

    //OBTEM O NOME DA THREAD QUE CHAMOU O METODO
    String nome = Thread.currentThread().getName();

    //ENQUANTO NÃO HOUVER BUFFERS VAZIOS, COLOCA A THREAD EM ESTADO DE ESPERA
    while (buffersOcupados == 1) {

      //APRESENTA INFORMAÇÕES DE THREAD BUFFER E ENTÃO ESPERA
      try {
        System.err.println(nome + " tentando escrever.");
        displayState("Buffer cheio. " + nome + " em espera.");
        wait();//ESPERA ATÉ O BUFFER ESVAZIAR

      } catch (InterruptedException exception) {
        //SE A THREAD A ESPERA FOR INTERROMPIDA, IMPRIME UMA CÓPIA DA PILHA
        exception.printStackTrace();
      }


    }

    buffer = valor;// COLOCA O NOVO VALOR NO BUFFER

    //INDICA QUE O PRODUTOR NÃO PODE ARMAZENAR OUTRO VALOR ATÉ QUE O CONSUMIDOR RECUPERO O VALOR CORRENTE DO BUFFER
    buffersOcupados++;
    displayState(nome + " escreveu " + buffer + ".");
    notify();//MANDA A THREAD A ESPERA ENTRAR NO MODO DE PRONTO


  }

  //RETORNA O VALOR DO BUFFER
  public synchronized int get() {

    //OBTEM O NOME DA THREAD QUE CHAMOU O METODO
    String nome = Thread.currentThread().getName();

    while (buffersOcupados == 0) {
      try {
        System.err.println(nome + " tentando ler.");
        displayState("Buffer vazio. " + nome + " em espera.");
        wait();//ESPERA ATÉ O BUFFER CONTER NOVOS VALORES
      } catch (InterruptedException exception) {
        //SE A THREAD A ESPERA FOR INTERROMPIDA, IMPRIME UMA CÓPIA DA PILHA
        exception.printStackTrace();
      }
    }

    //INDICA QUE O PRODUTOR NÃO PODE ARMAZENAR OUTRO VALOR ATÉ QUE O CONSUMIDOR RECUPERO O VALOR CORRENTE DO BUFFER
    buffersOcupados--;

    displayState(nome + " leu " + buffer);
    notify();//MANDA A THREAD A ESPERA ENTRAR NO MODO DE PRONTO
    return buffer;

  }

  //EXIBE A OPERAÇÃO CORRENTE E O ESTADO DO BUFFER
  public void displayState(String operacao) {

    StringBuffer outputLine = new StringBuffer(operacao);
    outputLine.setLength(40);
    outputLine.append(buffer + "\t\t" + buffersOcupados);
    System.err.println(outputLine);

  }
}
