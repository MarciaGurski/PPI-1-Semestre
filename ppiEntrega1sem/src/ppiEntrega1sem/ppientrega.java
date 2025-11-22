package ppiEntrega1sem;
import java.util.*;
public class ppientrega {

	public static void main(String[] args) {
									
			Scanner teclado = new Scanner (System.in);
					
		String numero, original, invertida, resultadoP="", resultadoF;
		int base=0, tamanho, i, numInt=0, opcao, numeroq=0, resto=0, resultado=0, decimal=0;
				double potencia;
								
				System.out.print ("Digite a opção que se refere a conversão desejada: "
					+ "\n1- decimal para binário"
					+ "\n2- decimal para octal"
					+ "\n3- decimal para hexadecimal"
					+ "\n4- binário para decimal"
					+ "\n5- octal para decimal"
					+ "\n6- hexadecimal para decimal"
					+ "\n7- binário para hexadecimal"
					+ "\n8- hexadecimal para binário"
					+ "\n9- binário para octal"
					+ "\n10- octal para binário"
					+ "\nOpção: ");
						opcao = teclado.nextInt();
							teclado.nextLine();
						
					if (opcao==1) {base=2;
					}
					if (opcao==2) {base=8;
					}
					if (opcao==3) {base=16;
					}
					if (opcao==4) {base=2;
					}
					if (opcao==5) {base=8;
					}	
					if (opcao==6) {base=16;
					}	
					if (opcao==7) {base=2;
					}	
					if (opcao==8) {base=16;
					}	
					if (opcao==9) {base=2;
					}	
					if (opcao==10) {base=8;
					}	//FIM DO MENU		
						
					switch (opcao) {
						case 1,2,3:
						 	System.out.print ("Digite um número: ");
								numeroq= teclado.nextInt();
							
					if(numeroq == 0){
						System.out.println("O resultado da conversão é 0");
					} else {
						while (numeroq>0) {
							resto=numeroq%base;
									
							if (resto<10) {
								resultadoP += resto;
							}
							if (resto==10) {
								resultadoP+="A";
							}
							if (resto==11) {
								resultadoP+="B";
							}
							if (resto==12) {
								resultadoP+="C";
							}
							if (resto==13) {
								resultadoP+="D";
							}
							if (resto==14) {
								resultadoP+="E";
							}
							if (resto==15) {
								resultadoP+="F";
							}	
								numeroq=numeroq/base;
						}
						original = resultadoP;
						resultadoF = new StringBuilder (original).reverse().toString();
						System.out.print("O resultado da conversão é "+ resultadoF);
					}	
					}		//TERMINA O CÓDIGO 123
							
					switch (opcao) {
						case 4,5,6:
						System.out.print ("Digite um número: ");
							numero= teclado.nextLine();
						original = numero;
						invertida = new StringBuilder (original).reverse().toString();
								
								char [] termo = invertida.toCharArray();
							
								tamanho= invertida.length();
							
								for (i=tamanho-1; i>=0; i--) {
									numInt= termo[i] - '0';
								
									if (termo[i]=='A' || termo[i]=='a') {
										numInt=10;
									}
									if (termo[i]=='B' || termo[i]=='b') {
										numInt=11;
									}
									if (termo[i]=='C' || termo[i]=='c') {
										numInt=12;
									}
									if (termo[i]=='D' || termo[i]=='d') {
										numInt=13;
									}
									if (termo[i]=='E' || termo[i]=='e') {
										numInt=14;
									}
									if (termo[i]=='F' || termo[i]=='f') {
										numInt=15;
									}
									potencia= Math.pow(base,i)*numInt;
									resultado+=potencia;
								}
						System.out.print("O resultado da conversão é " + resultado);
							} //TERMINA O CODIGO 456
					
					switch (opcao) {
						case 7,8,9,10:	
							System.out.print ("Digite um número: ");
								numero= teclado.nextLine();
								
						original = numero;
								
						invertida = new StringBuilder (original).reverse().toString();
						
								char [] termo = invertida.toCharArray();
					
								tamanho= invertida.length();
					
								for (i=tamanho-1; i>=0; i--) {
										numInt= termo[i] - '0';
						
										if (termo[i]=='A' || termo[i]=='a') {
											numInt=10;
										}
										if (termo[i]=='B' || termo[i]=='b') {
											numInt=11;
										}
										if (termo[i]=='C' || termo[i]=='c') {
											numInt=12;
										}
										if (termo[i]=='D' || termo[i]=='d') {
											numInt=13;
										}
										if (termo[i]=='E' || termo[i]=='e') {
											numInt=14;
										}
										if (termo[i]=='F' || termo[i]=='f') {
											numInt=15;
										}
									potencia= Math.pow(base,i)*numInt;
										decimal+=potencia;
						}//TERMINA A PRIMEIRA PARTE - ENCONTRA O DECIMAL
								
								if(decimal == 0){
				                    System.out.println("O resultado da conversão é 0");
				                } else {
				                	
				                while (decimal>0) {
									if (opcao==7) {base = 16;
									}	
									if (opcao==8) {base = 2;
									}	
									if (opcao==9) {base = 8;
									}	
									if (opcao==10) {base = 2;
									}	
										resto=decimal%base;
																				
										if (resto<10) {
											resultadoP += resto;
										}
										if (resto==10) {
											resultadoP+="A";
										}
										if (resto==11) {
											resultadoP+="B";
										}
										if (resto==12) {
											resultadoP+="C";
										}
										if (resto==13) {
											resultadoP+="D";
										}
										if (resto==14) {
											resultadoP+="E";
										}
										if (resto==15) {
											resultadoP+="F";
										}	
										decimal=decimal/base;
									}
										original = resultadoP;
						resultadoF = new StringBuilder (original).reverse().toString();
						System.out.print("O resultado da conversão é "+ resultadoF);
				                }
					}
			}
		}

