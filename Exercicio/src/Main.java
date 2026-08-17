//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        String []gabarito = new String[8];
        int []notasAlunos = new int[10];
        int []alunos = new int[10];
        System.out.println("Insira o gabarito de 8 questões com cada alternativa de cada vez: ");
        for(int i = 0; i<8; i++){
            gabarito[i] = entrada.nextLine();
        }
        for(int i = 0; i<10; i++){
            System.out.println("Insira o número do aluno: ");
            alunos[i] = entrada.nextInt();
            entrada.nextLine();
            int acertos = 0;
            System.out.println("Insira as respostas do aluno uma a uma: ");
            for(int j = 0; j<8; j++){
                String resposta = entrada.nextLine();
                if(resposta.equals(gabarito[j]))
                    acertos++;
            }
            notasAlunos[i] = acertos;
        }

        int aprovados = 0;
        for(int i = 0; i<10; i++){
            if(notasAlunos[i]>=6)
                aprovados++;
            System.out.println("Aluno "+ alunos[i] +" - "+notasAlunos[i]+ " Acertos.");
        }
        System.out.println("Porcentagem de aprovação: " + aprovados*10+"%");
    }
}
