package test;

import pacotes.Pacote;
import org.junit.Test;
import static org.junit.Assert.*;  

public class PacoteTest {
  
  @Test
  public void positiveTest() {
    Pacote casoUm = new Pacote('F', 'A', 'N', 1.0);
    assertEquals(6.0, casoUm.calcularFrete(), 0);

    Pacote casoDois = new Pacote('L', 'A', 'E', 10.0);
    assertEquals(30.0, casoDois.calcularFrete(), 0);

    Pacote casoTres = new Pacote('F', 'A', 'N', 25.0);
    assertEquals(50.0, casoTres.calcularFrete(), 0);

    Pacote casoQuatro = new Pacote('L', 'S', 'E', 15.0);
    assertEquals(30.0, casoQuatro.calcularFrete(), 0);

    Pacote casoCinco = new Pacote('F', 'S', 'N', 15.0);
    assertEquals(30.0, casoCinco.calcularFrete(), 0);

    Pacote casoSeis = new Pacote('F', 'S', 'E', 15.0);
    assertEquals(45.0, casoSeis.calcularFrete(), 0);

    Pacote casoSete = new Pacote('F', 'S', 'E', 25.0);
    assertEquals(50.0, casoSete.calcularFrete(), 0);
  }

  @Test
  public void negativeTest() {
    Pacote casoUm = new Pacote('L', 'A', 'N', -100.0);
    assertEquals(-1.0, casoUm.calcularFrete(), 0);

    Pacote casoDois = new Pacote('X', 'A', 'N', 10.0);
    assertEquals(-2.0, casoDois.calcularFrete(), 0);

    Pacote casoTres = new Pacote('L', 'X', 'N', 10.0);
    assertEquals(-3.0, casoTres.calcularFrete(), 0);

    Pacote casoQuatro = new Pacote('L', 'A', 'X', 10.0);
    assertEquals(-4.0, casoQuatro.calcularFrete(), 0);
  }

  @Test
  public void boundaryTest() {
    Pacote casoUm = new Pacote('L', 'A', 'N', 0.001);
    assertEquals(6.0, casoUm.calcularFrete(), 0);
    
    Pacote casoDois = new Pacote('L', 'A', 'N', 1.999);
    assertEquals(6.0, casoDois.calcularFrete(), 0);
    
    Pacote casoTres = new Pacote('L', 'A', 'N', 2.0);
    assertEquals(6.0, casoTres.calcularFrete(), 0);

    Pacote casoQuatro = new Pacote('L', 'A', 'N', 2.001);
    assertEquals(6.003, casoQuatro.calcularFrete(), 0);

    Pacote casoCinco = new Pacote('L', 'A', 'N', 19.999);
    assertEquals(59.997, casoCinco.calcularFrete(), 0);

    Pacote casoSeis = new Pacote('L', 'A', 'N', 20.0);
    assertEquals(60.0, casoSeis.calcularFrete(), 0);

    Pacote casoSete = new Pacote('L', 'A', 'N', 20.001);
    assertEquals(40.002, casoSete.calcularFrete(), 0);

    Pacote casoOito = new Pacote('F', 'S', 'E', 2.001);
    assertEquals(6.003, casoOito.calcularFrete(), 0);

    Pacote casoNove = new Pacote('F', 'S', 'E', 19.999);
    assertEquals(59.997, casoNove.calcularFrete(), 0);

    Pacote casoDez = new Pacote('F', 'S', 'E', 20.001);
    assertEquals(40.002, casoDez.calcularFrete(), 0);
  }
}
