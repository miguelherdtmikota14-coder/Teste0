
package teste0;

import java.util.Scanner;

public class Teste0 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);  
        System.out.println("Digite um numero");
        byte num = sc.nextByte();
        System.out.println("Digite outro numero");
        byte outro = sc.nextByte();
         
        int numtotal = num + outro;
        System.out.println(numtotal);
    }
    
}
