package lista03;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int codCombustivel = sc.nextInt();
		int qntdAlcool = 0, qntdGasolina = 0, qntdDiesel = 0;
		
		while (codCombustivel != 4) {
			if (codCombustivel == 4) {
				break;
			}
			
			if (codCombustivel != 3 && codCombustivel != 2 && codCombustivel != 1) {
				codCombustivel = sc.nextInt();
				continue;
			}
			
			if (codCombustivel == 1) {
				qntdAlcool += 1;
			} else if (codCombustivel == 2) {
				qntdGasolina += 1;
			} else {
				qntdDiesel += 1;
			}
			
			codCombustivel = sc.nextInt();
		};
		
		System.out.println("MUITO OBRIGADO");
		System.out.printf("Alcool: %d\n", qntdAlcool);
		System.out.printf("Gasolina: %d\n", qntdGasolina);
		System.out.printf("Diesel: %d\n", qntdDiesel);
		
		sc.close();

	}

}
