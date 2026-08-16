//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Insira o número de matrículas n: ");
        int n = entrada.nextInt();
        int []progModular = new int[n];
        int []calculo = new int[n];
        System.out.println("Insira as "+n+" matrículas de Programação Modular: ");
        for(int i = 0; i<n; i++){
            progModular[i] = entrada.nextInt();
        }
        System.out.println("Insira as "+n+" matrículas de Cálculo: ");
        for(int i = 0; i<n; i++){
            calculo[i] = entrada.nextInt();
        }

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(progModular[i] == calculo[j]){
                    System.out.println("Matrícula " + progModular[i] + " nas duas matérias.");
                }
            }
        }
    }
}
