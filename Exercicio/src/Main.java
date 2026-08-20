//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int []itens = new int[10];
        float []precos = new float[10];
        float valorTotalVendido = 0;
        for(int i = 0; i<10; i++){
            System.out.println("Insira o valor do item " + (i+1) + ":");
            precos[i] = entrada.nextFloat();
            System.out.println("Insira a quantidade do item " + (i+1) + ":");
            itens[i] = entrada.nextInt();
            valorTotalVendido+=precos[i]*itens[i];
        }
        float comissaoVendedor = (valorTotalVendido/100)*5;

        int indiceItemMaisVendido = 0;

        for(int i = 0; i<10; i++){
            if(itens[i]>itens[indiceItemMaisVendido])
                indiceItemMaisVendido = i;
        }

        for(int i = 0; i<10; i++){
            System.out.printf("Item %d - Quantidade Vendida (%d) - Valor Unitário (R$%.2f) - Valor Total (R$%.2f)%n",i+1,itens[i],precos[i],itens[i]*precos[i]);
        }
        System.out.println("O item mais vendido foi o "+(indiceItemMaisVendido+1)+" com " + itens[indiceItemMaisVendido] +" unidades.");
        System.out.println("Valor geral das vendas: R$" + valorTotalVendido);

    }
}
