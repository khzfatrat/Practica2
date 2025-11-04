package Pract;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		//
			//
			Scanner sc = new Scanner(System.in);
			Metodos metodos = new Metodos();
			//
			int numCuentas = metodos.obtenerEnteros("Introduce un numero entero positivo: ");
			System.out.println();
			//
			ArrayList<Cuenta> cuentas = metodos.llenarCuentas(numCuentas);
			System.out.println();
			//
			metodos.hacerOperaciones(cuentas);
		//
	}
}
