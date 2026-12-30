package contable;
public class Facturacion {
  public static double calcular(double subtotal, double descuento) {
    return subtotal - descuento + subtotal * 0.15D;
  }
}
