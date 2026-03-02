package view;

import javax.swing.JOptionPane;
import controller.SomatoriaFatorialController;

public class Principal
{
  public static void main(String[] args) 
  {
    SomatoriaFatorialController c = new SomatoriaFatorialController();
    int n = lerInt("> 0", "Informe N (>= 1):", 1, Integer.MAX_VALUE);
    double s = c.somatoria(n);
    JOptionPane.showMessageDialog(null, String.format("S(N=%d) = %.6f", n, s));
    System.exit(0);
  }
  private static int lerInt(String regra, String msg, int min, int max) {
    while (true) 
    {
      String s = JOptionPane.showInputDialog(msg);
      if (s == null) System.exit(0);
      try 
      {
        int v = Integer.parseInt(s);
        if (v >= min && v <= max) return v;
      } catch (Exception ignored) {}
      JOptionPane.showMessageDialog(null, "Entrada inválida. Regra: " + regra);
    }
  }
}
