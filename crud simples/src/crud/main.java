package crud;

import java.util.ArrayList;
import java.util.Scanner;

public class main {
        static Scanner sc = new Scanner(System.in);
        static ArrayList<String> names = new ArrayList<>();
        public static void main(String[] args) {

            int opc;
            do {
                System.out.println("======= MENU =======");
                System.out.println("1 - Cadastrar");
                System.out.println("2 - Listar");
                System.out.println("3 - Alterar");
                System.out.println("4 - Excluir");
                System.out.println("0 - Sair");
                System.out.println("Digite uma opc:");
                opc = sc.nextInt();
                switch(opc){
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        alterar();
                        break;
                    case 4:
                        excluir();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                    default:
                        System.out.println("Opção Invalida");
                }

            }while (opc != 0);
        }
        public static void cadastrar(){
            System.out.println("Digite seu nome: ");
            String nome = sc.next();
            names.add(nome);
            System.out.println("Cadastrado com sucesso!");
        }
        public static void listar(){
            System.out.println("Listando:");
            for(String num : names){
                System.out.println(num);
            }
        }

        public static void alterar(){
            listar();
            System.out.println("Digite o indice que você quer trocar o nome: ");
            int indice = sc.nextInt();
            sc.nextLine();
            if (indice > 0 && indice < names.size()){
                System.out.println("Digite seu nome: ");
                names.set(indice, sc.nextLine());
                System.out.println("Alterado com sucesso!");
            }else {
                System.out.println("Opção  Invalida");
            }
        }

        public static void excluir(){
            listar();
            System.out.println("Digite o indice que quer excluir:");
            int indice = sc.nextInt();
            sc.nextLine();
            if(indice > 0 && indice < names.size()){
                names.remove(indice);
                System.out.println("Excluido com sucesso!");
            }else {
                System.out.println("Opção Invalida");
            }
    }
}
