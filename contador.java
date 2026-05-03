import java.util.*;

public class contador {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Digite um número: ");
    int numero = sc.nextInt();

    System.out.println("Digite outro número: ");
    int numero2 = sc.nextInt();

    try {
      contar(numero, numero2);
    }catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
    sc.close();
  }

  static void contar(int numero, int numero2) {
    if (numero > numero2) {
      throw new IllegalArgumentException("O Segundo número deve ser maior que o primeiro.");
    }
    int quantidade = numero2 - numero;
    for (int i = 1; i < quantidade; i++) {
      System.out.println("Imprindo número: " + i);
    }
  }
}
