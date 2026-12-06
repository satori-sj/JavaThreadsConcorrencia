package execucaoconcorrente;

//UnsynchronizedBuffer REPRESENTA UM ÚNICO INTEIRO COMPARTILHADO
public class UnsynchronizedBuffer implements Buffer {

  private int buffer = -1;

  //COLOCA O VALOR NO BUFFER
  public void set(int valor) {
    System.err.println(Thread.currentThread().getName() + " escreve " + valor);
    buffer = valor;
  }

  //RETORNA O VALOR DO buffer
  public int get() {
    System.err.println(Thread.currentThread().getName() + " lê " + buffer);
    return buffer;
  }

}
