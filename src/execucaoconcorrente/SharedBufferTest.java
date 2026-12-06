package execucaoconcorrente;


// SharedBufferTestSincronizado CRIA THREADS PRODUTOR E CONSUMIDOR
public class SharedBufferTest {

  static void main() {

    //CRIA O OBJETO COMPARTILHADO USADO POR THREADS
    Buffer sharedLocation = new UnsynchronizedBuffer();

    //CRIA OS OBJETOS Produtor e Consumidor
    Produtor produtor = new Produtor(sharedLocation);
    Consumidor consumidor = new Consumidor(sharedLocation);

    //INICIA AS THREADS
    produtor.start();
    consumidor.start();

  }

}
