//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        System.out.println("Insira o número que deseja calcular o fatorial: ");
        Scanner entrada = new Scanner(System.in);
        int n = entrada.nextInt();
        int fatorial = 1;
        for(int i = 1; i<=n; i++){
            fatorial = (fatorial*i);
        }
        System.out.println(fatorial);
    }
}
