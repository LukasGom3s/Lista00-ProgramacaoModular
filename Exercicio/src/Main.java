//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        String []genero = new String[100];
        String []corOlhos = new String[100];
        String []corCabelos = new String[100];
        int []idades = new int[100];

        int habitantes = 0;
        int indiceDados = 0;
        System.out.println("Insira a idade do habitante: ");
        int idade = entrada.nextInt();
        entrada.nextLine();
        while(idade != -1){
            idades[indiceDados] = idade;
            System.out.println("Insira o gênero do habitante (feminino/masculino): ");
            genero[indiceDados] = entrada.nextLine();
            System.out.println("Insira a cor do cabelo do habitante (loiro/castanho/preto): ");
            corCabelos[indiceDados] = entrada.nextLine();
            System.out.println("Insira a cor dos olhos do habitante (azul/verde/castanho): ");
            corOlhos[indiceDados] = entrada.nextLine();
            indiceDados++;
            habitantes++;
            System.out.println("Insira a idade do habitante: ");
            idade = entrada.nextInt();
            entrada.nextLine();
        }

        int maiorIdade = idades[0];
        int menorIdade = idades[1];
        int individuosFiltro = 0;
        for(int i =0; i<habitantes; i++){
            if(idades[i]>maiorIdade)
                maiorIdade = idades[i];
            if(idades[i]<menorIdade){
                menorIdade = idades[i];
            }
            if((genero[i].equals("feminino")) && (18<=idades[i]) && (idades[i]<=35) && (corCabelos[i].equals("loiro")) && (corOlhos[i].equals("verde"))){
                individuosFiltro++;
            }
        }
        System.out.println("Maior idade: " + maiorIdade);
        System.out.println("Menor idade: " + menorIdade);
        System.out.println("Individuos filtro: " + individuosFiltro);
    }
}
