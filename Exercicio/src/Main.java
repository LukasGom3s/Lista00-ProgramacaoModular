//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        System.out.println("Insira os 3 valores para o vetor: ");
        Scanner entrada = new Scanner(System.in);

        // Preenchendo o vetor!
        int []vetor = new int[3];
        for(int i =0; i<3; i++) {
            vetor[i] = entrada.nextInt();
        }

        // Achando o maior e menor
        int maior = vetor[0];
        int menor = vetor[0];
        for(int i=0; i<vetor.length; i++){
            if(vetor[i]>maior){
                maior = vetor[i];
            }
            if(vetor[i]<menor){
                menor = vetor[i];
            }
        }
        System.out.println("O menor número é: " + menor);
        System.out.println("O maior numéro é: " + maior);

        // X está no intervalo entre Y e Z ou não.
        if(vetor[0]>vetor[1] && vetor[0]<vetor[2]){
            System.out.println("X está no intervalo entre Y e Z.");
        }else{
            System.out.println("X não está no intervalo entre Y e Z.");
        }

        // X é divisível por Y ou Z?
        if(vetor[0]%vetor[1] == 0){
            System.out.println("X é divisível por Y!");
        }
        if(vetor[0]%vetor[2] == 0) {
            System.out.println("X é divisível por Z!");
        }
    }
}
