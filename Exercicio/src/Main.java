//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Insira o número de elementos do vetor X: ");
        int n = entrada.nextInt();
        int []vetorX = new int[n];
        System.out.println("Insira os elementos do vetor X: ");
        for(int i = 0; i<vetorX.length; i++){
            vetorX[i] = entrada.nextInt();
        }
        System.out.println("Insira o número de elementos do vetor Y: ");
        int m = entrada.nextInt();
        int []vetorY = new int[m];
        System.out.println("Insira os elementos do vetor Y: ");
        for(int i = 0; i<vetorY.length; i++){
            vetorY[i] = entrada.nextInt();
        }
        int []vetorZ = new int[n+m];
        int indiceZ = 0;
        for(int i=0; i<n; i++){
            boolean existe = false;
            for(int j=0; j<m; j++){
                if(vetorX[i]==vetorY[j]) {
                    existe = true;
                }
            }
            if (existe == false){
                vetorZ[indiceZ] = vetorX[i];
                indiceZ++;
            }
        }
        for(int i = 0; i<m; i++){
            vetorZ[indiceZ] = vetorY[i];
            indiceZ++;
        }
        for(int i = 0; i<indiceZ; i++){
            System.out.println(vetorZ[i]);
        }
    }
}
