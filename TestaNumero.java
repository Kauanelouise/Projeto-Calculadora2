package poo;

import java.util.HashMap;
import java.util.Scanner;

public class TestaNumero {
    public static void main(String[] args) {
        Numero n = new Numero(); 

        boolean continuar = true;

        Scanner scan = new Scanner (System.in);
        
        while (continuar) {
            double x = 0;
            double y =0;
            int operacao = 0;
            System.out.println("digite a operação que deseja realizar:"    
                        +                    "\n1 para soma" 
                        +              "\n2 para subtração"                            
                        +                    "\n3 para multiplicação"
                        +                    "\n4 para divisão"
                        +                    "\n ou 0 para finalizar o programa"
            );

            operacao = scan.nextInt();

                if (operacao == 0) {
                    continuar = false;
                    return;
                }

                    System.out.println("informe o valor do primeiro número");
                    x = scan.nextDouble();

                    System.out.println("informe o valor do segundo número");
                    y = scan.nextDouble();

                switch (operacao) {
                    case 1 :
                        imprimecalculadora(operacao, n.soma(x, y), x, y);
                        break;
                    case 2 :
                        imprimecalculadora(operacao, n.subtracao(x, y), x, y);
                        break;
                    case 3 :
                        imprimecalculadora(operacao, n.multiplicacao(x, y), x, y);
                        break;
                    case 4 :
                        imprimecalculadora(operacao, n.divisao(x, y), x, y);
                        break;
                }
            }
        scan.close();



    }

    static void imprimecalculadora(int operacao, double resultado, double x, double y){
        HashMap<Integer, String> mapOperacao = new HashMap<>();
        mapOperacao.put (  1, " somando");
        mapOperacao.put (  2, " subtraindo");
        mapOperacao.put (  3, " multiplicando");
        mapOperacao.put (  4, " dividindo");


        System.out.println("\n o resultado de "+ x + mapOperacao.get(operacao) + " por " + y + "é igual a " + resultado + "\n");
    }

}
