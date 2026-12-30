package contable;
public class Facturacion {
  public static double calcular(double subtotal, double descuento) {
    double base = subtotal - descuento;
    return base + base * 0.15D;
  }
}