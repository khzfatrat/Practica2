package Pract;

import java.util.ArrayList;
import java.util.Scanner;

public class Metodos {
	//
		Scanner sc = new Scanner(System.in);
		//Metodo para pedir datos enteros
		public int obtenerEnteros(String mensaje) {
			boolean esEntero = false;
			int numero = 0;
			while(!esEntero) {
				try {
					System.out.print(mensaje);
					numero = Math.abs(sc.nextInt());
					esEntero = true;
					
				}catch(Exception ex) {
					
					System.out.println();
					System.out.println("Error: " + ex.getMessage());
					System.out.println();
					sc.nextLine();
				}
			}
			sc.nextLine();
			return numero;
		}
		
		//Metodo para pedir datos flotantes
		public double obtenerFlotantes(String mensaje) {
			boolean esDecimal = false;
			double numero = 0;
			while(!esDecimal) {
				try {
					System.out.print(mensaje);
					numero = Math.abs(sc.nextDouble());
					if(numero < 1) {
						System.out.println();
						System.out.println("No se puede meter una cantidad menor a 1");
						System.out.println();
					}else {

						esDecimal = true;
					}
					
				}catch(Exception ex) {
					
					System.out.println();
					System.out.println("Error: " + ex.getMessage());
					System.out.println();
					sc.nextLine();
				}
			}
			sc.nextLine();
			return numero;
		}
		
		//Metodo para obtener cadenas
		public String obtenerCadenas(String mensaje) {
			boolean esCadena = false;
			String cadena =  "";
			while(!esCadena) {
				try {
					System.out.print(mensaje);
					cadena = sc.nextLine();
					esCadena = true;
					
				}catch(Exception ex) {
					
					System.out.println();
					System.out.println("Error: " + ex.getMessage());
					System.out.println();
					sc.nextLine();
				}
			}
			return cadena;
		}
		
		//Metodo para llenar las cuentas
		public ArrayList<Cuenta> llenarCuentas(int numeroCuentas) {
			ArrayList<Cuenta> cuentas = new ArrayList<>();
			for(int i = 1; i <= numeroCuentas; i++ ) {
				Cuenta cuenta = new Cuenta();
				cuenta.setNombre(obtenerCadenas("Ingresa el nombre de la cuenta " + (i) + ": "));
				System.out.println();
				cuenta.setSaldo(obtenerFlotantes("Ingresa el sueldo inicial de la cuenta " + cuenta.getNombre() + ": "));
				cuentas.add(cuenta);
				System.out.println();
			}
			return cuentas;
		}
		
		//Metodo para mostrar las cuentas
		public void mostrarCuentas(ArrayList<Cuenta> cuentas) {
			int contador = 0;
			for(Cuenta listaCuentas: cuentas) {
				System.out.println((contador+1) + ". " + listaCuentas.getNombre());
				contador++;
			}
			contador = 0;
		}
		
		//Metodo para hacer operaciones en las cuentas
		public void hacerOperaciones(ArrayList<Cuenta> listaCuentas) {
			boolean centinela = false;
			while(!centinela) {
				int opciones = obtenerEnteros("1. para introducir saldo a una cuenta\n2. para transferir de una cuenta a otra\n3. para retirar de una cuenta\n4. para ver el saldo de una cuenta\n5. para salir\n ¿Cual opcion eliges?: ");
				System.out.println();
				if(opciones == 1) {
					try {
						System.out.println();
						mostrarCuentas(listaCuentas);
						System.out.println();
						int numCuenta = obtenerEnteros("Introduce la cuenta la cual quieres introducir saldo: ");
						Cuenta cuenta = listaCuentas.get(numCuenta-1);
						double saldo = cuenta.getSaldo();
						cuenta.setSaldo(saldo + (obtenerFlotantes("Introduce la cantidad a introducir a la cuenta: ")));
						System.out.println();
						
					}catch(Exception ex) {
						
						System.out.println();
						System.out.println("Error: "+ ex.getMessage());
						System.out.println();
					}
					
					
				}else if(opciones == 2) {
					try {
						System.out.println();
						mostrarCuentas(listaCuentas);
						System.out.println();
						int numCuentaPrincipal = obtenerEnteros("Introduce la cuenta la cual quieres que deposite: ");
						System.out.println();
						int numCuentaSecundaria = obtenerEnteros("Introduce la cuenta la cual quieres que le caiga el deposito: ");
						Cuenta cuentaPrincipal = listaCuentas.get(numCuentaPrincipal-1);
						Cuenta cuentaSecundaria = listaCuentas.get(numCuentaSecundaria-1);
						System.out.println();
						double saldo = obtenerFlotantes("Introduce la cantidad a depositar: ");
						if(saldo > cuentaPrincipal.getSaldo()) {
							System.out.println();
							System.out.println("Error, tu saldo es insuficiente");
							System.out.println();
							
						}else {
							
							cuentaPrincipal.setSaldo(cuentaPrincipal.getSaldo() - saldo);
							cuentaSecundaria.setSaldo(cuentaSecundaria.getSaldo() + saldo);
						}
						
					}catch(Exception ex) {
						
						System.out.println();
						System.out.println("Error: "+ ex.getMessage());
						System.out.println();
					}
					
					
				}else if(opciones == 3) {
					try {
						System.out.println();
						mostrarCuentas(listaCuentas);
						System.out.println();
						int numCuenta = obtenerEnteros("Introduce la cuenta la cual quieres retirar: ");
						System.out.println();
						Cuenta cuenta = listaCuentas.get(numCuenta-1);
						double saldo = obtenerFlotantes("Introduce la cantidad a retirar: ");
						if(saldo > cuenta.getSaldo()) {
							System.out.println();
							System.out.println("Tu saldo es insuficiente");
							System.out.println();
							
						}else {
							cuenta.setSaldo(cuenta.getSaldo() - saldo);
						}
						
					}catch(Exception ex) {
						
						System.out.println();
						System.out.println("Error: "+ ex.getMessage());
						System.out.println();
					}
					
					
				}else if(opciones == 4) {
					try {
						System.out.println();
						mostrarCuentas(listaCuentas);
						System.out.println();
						int numCuenta = obtenerEnteros("¿De cual cuanta quieres ver informacion?: ");
						System.out.println();
						Cuenta cuenta = listaCuentas.get(numCuenta-1);
						System.out.println("Nombre de la cuenta: " + cuenta.getNombre());
						System.out.println("Saldo de la cuenta: " + cuenta.getSaldo());
						
					}catch(Exception ex) {
						
						System.out.println();
						System.out.println("Error: "+ ex.getMessage());
						System.out.println();
					}
					
				}else if(opciones == 5) {
					break;
					
				}else {
					
					System.out.println();
					System.out.println("Error, esa opciono no existe");
					System.out.println();
				}
			}
		}
	//
}
