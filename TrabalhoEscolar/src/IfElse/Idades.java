package IfElse;

import java.util.Scanner;

public class Idades {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
			
		boolean cond = false;	
		while (!cond) {
		try {
			System.out.print("Coloque sua idade: ");
			int idade = sc.nextInt();
			
		
		if (idade >= 0 && idade <= 12) {
			System.out.println("Criança");
			cond = true;
		} else  if (idade >= 13  && idade <= 17 ){
			System.out.println("Adolescente");
			cond = true;
			
		} else  if (idade >= 18 && idade <= 59 ){
			System.out.println("Adulto");
			cond = true;
			
		} else  if (idade >= 60 && idade <= 100 ){
			System.out.println("Idoso");
			cond = true;
			
		} else if (idade > 100) {
			System.out.println("Ancião");
			cond = true;
		
		} else {
			System.out.println("Idade inválida\n");
		
		}
		} catch (Exception e) {
			sc.nextLine();
			System.out.println("\nPrecia ser um número\n");
		}
		}	
	}
}
