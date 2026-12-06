package programacaoconcorrente;


// SharedBufferTestSincronizado CRIA THREADS PRODUTOR E CONSUMIDOR
public class SharedBufferTestSincronizado {

  static void main(String[] args) {

    //CRIA O OBJETO COMPARTILHADO USADO POR THREADS
    SynchronizedBuffer sharedLocation = new SynchronizedBuffer();


    //APRESENTA OS CABEÇALHOS DE COLUNAS PARA A SAÍDA DOS RESULTADOS
    StringBuffer columnHeads = new StringBuffer("Operação");
    columnHeads.setLength(40);
    columnHeads.append("BUFFER\t\tContagem de Ocupados");
    System.err.println(columnHeads);
    System.err.println();
    sharedLocation.displayState("Estado Inicial");


    //CRIA OS OBJETOS Produtor e Consumidor
    Produtor produtor = new Produtor(sharedLocation);
    Consumidor consumidor = new Consumidor(sharedLocation);

    //INICIA AS THREADS
    produtor.start();
    consumidor.start();

  }

}
