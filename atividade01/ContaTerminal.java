package atividade01;
import java.util.Scanner;

public class ContaTerminal {
    
    /*OUTLAW BANK */
    private int numero;
    private String agencia;
    private String autor;
    private double saldo;

    public ContaTerminal(int numero, String agencia, String autor, double saldo) {
        this.numero = numero;
        this.agencia = agencia;
        this.autor = autor;
        this.saldo = saldo;
    }

    public void mostrarDados() {
        System.out.println("------- STATUS DA SUA CONTA OUTLAW BANK: -------");
        System.out.println("Olá " + autor + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo R$" + saldo + " já está disponível para saque!");
    }
    

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

        System.out.println("------- SEJA BEM VINDO AO OUTLAW BANK -------");
        System.out.println("Digite o numero da sua conta: ");
        int numero = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Digite a sua agência: ");
        String agencia = sc.nextLine();

        System.out.println("Digite seu nome: ");
        String autor = sc.nextLine();

        System.out.println("Digite seu saldo inicial: ");
        double saldo = sc.nextDouble();

        ContaTerminal contaTerminal = new ContaTerminal(numero, agencia, autor, saldo);
        contaTerminal.mostrarDados();

        sc.close();

    }
}
