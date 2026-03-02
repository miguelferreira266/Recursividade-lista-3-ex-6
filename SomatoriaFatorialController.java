package controller;

public class SomatoriaFatorialController 
{
  public double somatoria(int n) 
  {
    if (n == 1) return 1.0;                 
    return somatoria(n - 1) + 1.0 / fatorial(n); 
  }
  private long fatorial(int k) 
  {
    if (k <= 1) return 1L;      
    return k * fatorial(k - 1); 
  }
}
