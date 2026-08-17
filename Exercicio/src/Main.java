//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        String []meses = {"Janeiro","Fevereiro","Março","Abril","Maio","Junho","Julho","Agosto","Setembro","Outubro","Novembro","Dezembro"};
        int []temperaturas = new int[12];
        for(int i = 0; i<12; i++){
            System.out.println("Insira a temperatura média do mês de " + meses[i] + ":");
            temperaturas[i] = entrada.nextInt();
        }
        int maiorTemp = temperaturas[0];
        int mesMaiorTemp = 0;
        int menorTemp = temperaturas[0];
        int mesMenorTemp = 0;
        for(int i = 0; i<12; i++){
            if(temperaturas[i]>maiorTemp) {
                maiorTemp = temperaturas[i];
                mesMaiorTemp = i;
            }
            if(temperaturas[i]<menorTemp) {
                menorTemp = temperaturas[i];
                mesMenorTemp = i;
            }
        }
        System.out.println("A maior temperatura foi do mês de "+meses[mesMaiorTemp]+" com "+maiorTemp+"ºGraus.");
        System.out.println("A menor temperatura foi do mês de "+meses[mesMenorTemp]+" com "+menorTemp+"ºGraus.");
    }
}
